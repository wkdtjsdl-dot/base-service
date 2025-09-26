package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.dto.request.DepartmentSearchParam
import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.common.kor2dbc.vo.YNEnum
import com.idrsys.ailis.base.application.required.repository.DepartmentCustomRepository
import com.idrsys.ailis.base.generated.jooq.tables.CcoDept.CCO_DEPT
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import org.jooq.DSLContext
import org.jooq.impl.DSL
import org.springframework.data.domain.Sort
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository
import java.time.LocalDate
import java.time.LocalDateTime

@Repository
interface DepartmentDataRepository : CoroutineCrudRepository<Department, String>

@Repository
class DepartmentRepositoryImpl(
    private val departmentDataRepository: DepartmentDataRepository,
    private val dslContext: DSLContext,
    private val databaseClient: DatabaseClient
) : DepartmentCustomRepository {

    override fun findAll(): Flow<Department> {
        val query = dslContext
            .select(
                CCO_DEPT.DEPT_CD,
                CCO_DEPT.UP_DEPT_CD,
                CCO_DEPT.DEPT_NM,
                CCO_DEPT.DEPT_ABBR_NM,
                CCO_DEPT.DEPT_ENG_NM,
                CCO_DEPT.DEPT_ENG_ABBR_NM,
                CCO_DEPT.DEPT_LVL,
                CCO_DEPT.SORT_ORDER,
                CCO_DEPT.DEPTHEAD_ID,
                CCO_DEPT.DEPT_TYPE_CD,
                CCO_DEPT.LOC_DIV_CD,
                CCO_DEPT.DEPT_OPEN_DT,
                CCO_DEPT.DEPT_CLOSE_DT,
                CCO_DEPT.TEL_NO,
                CCO_DEPT.FAX_NO,
                CCO_DEPT.ZIPCD,
                CCO_DEPT.ADDR1,
                CCO_DEPT.ADDR2,
                CCO_DEPT.USE_YN,
                CCO_DEPT.CREATOR,
                CCO_DEPT.CREATE_DTIME,
                CCO_DEPT.UPDATER,
                CCO_DEPT.UPDATE_DTIME
            )
            .from(CCO_DEPT)
            .where(CCO_DEPT.USE_YN.eq(DSL.param("useYn", YNEnum.Y.name)))

        return databaseClient.sql(query.sql)
            .bind("useYn", YNEnum.Y.name)
            .fetch()
            .all()
            .map { row ->
                Department(
                    deptCd = row["dept_cd"] as String,
                    upDeptCd = row["up_dept_cd"] as String?,
                    deptNm = row["dept_nm"] as String,
                    deptAbbrNm = row["dept_abbr_nm"] as String?,
                    deptEngNm = row["dept_eng_nm"] as String?,
                    deptEngAbbrNm = row["dept_eng_abbr_nm"] as String?,
                    deptLvl = row["dept_lvl"] as Int,
                    sortOrder = row["sort_order"] as Int,
                    deptheadId = row["depthead_id"] as String?,
                    deptTypeCd = row["dept_type_cd"] as String,
                    locDivCd = row["loc_div_cd"] as String?,
                    deptOpenDt = row["dept_open_dt"] as LocalDate?,
                    deptCloseDt = row["dept_close_dt"] as LocalDate?,
                    telNo = row["tel_no"] as String?,
                    faxNo = row["fax_no"] as String?,
                    zipcd = row["zipcd"] as String?,
                    addr1 = row["addr1"] as String?,
                    addr2 = row["addr2"] as String?,
                    useYn = YNEnum.valueOf(row["use_yn"] as String),
                    creator = row["creator"] as String,
                    createDtime = row["create_dtime"] as LocalDateTime,
                    updater = row["updater"] as String,
                    updateDtime = row["update_dtime"] as LocalDateTime
                )
            }
            .asFlow()
    }

    override suspend fun save(department: Department): Department {
        return departmentDataRepository.save(department)
    }

    override suspend fun findById(deptCd: String): Department? {
        return departmentDataRepository.findById(deptCd)
    }

    override suspend fun existsById(deptCd: String): Boolean {
        return departmentDataRepository.existsById(deptCd)
    }

    override fun findForTree(param: DepartmentSearchParam, sort: Sort): Flow<Department> {
        val isSearchParamEmpty = param.deptNm.isNullOrBlank() && param.useYn == null

        val query = if (isSearchParamEmpty) {
            dslContext.selectFrom(CCO_DEPT)
                .orderBy(sort.toSortFields())
        } else {
            val treePath = DSL.name("tree_path")
            val d = CCO_DEPT.`as`("d")
            val tp = CCO_DEPT.`as`(treePath)

            val conditions = mutableListOf<org.jooq.Condition>()
            param.deptNm?.let { conditions.add(CCO_DEPT.DEPT_NM.likeIgnoreCase("%${it.trim()}%")) }
            param.useYn?.let { conditions.add(CCO_DEPT.USE_YN.eq(it.name)) }

            val anchor = dslContext.select(*CCO_DEPT.fields())
                .from(CCO_DEPT)
                .where(conditions)

            val ancestors = dslContext.select(*d.fields())
                .from(d)
                .join(tp).on(d.DEPT_CD.eq(tp.UP_DEPT_CD))

            val descendants = dslContext.select(*d.fields())
                .from(d)
                .join(tp).on(d.UP_DEPT_CD.eq(tp.DEPT_CD))

            dslContext.withRecursive(treePath).`as`(
                anchor.unionAll(ancestors).unionAll(descendants)
            )
            .selectDistinct(*CCO_DEPT.fields())
            .from(treePath)
            .orderBy(sort.toSortFields())
        }

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement.fetch()
            .all()
            .map { row ->
                 Department(
                    deptCd = row["dept_cd"] as String,
                    upDeptCd = row["up_dept_cd"] as String?,
                    deptNm = row["dept_nm"] as String,
                    deptAbbrNm = row["dept_abbr_nm"] as String?,
                    deptEngNm = row["dept_eng_nm"] as String?,
                    deptEngAbbrNm = row["dept_eng_abbr_nm"] as String?,
                    deptLvl = row["dept_lvl"] as Int,
                    sortOrder = row["sort_order"] as Int,
                    deptheadId = row["depthead_id"] as String?,
                    deptTypeCd = row["dept_type_cd"] as String,
                    locDivCd = row["loc_div_cd"] as String?,
                    deptOpenDt = row["dept_open_dt"] as LocalDate?,
                    deptCloseDt = row["dept_close_dt"] as LocalDate?,
                    telNo = row["tel_no"] as String?,
                    faxNo = row["fax_no"] as String?,
                    zipcd = row["zipcd"] as String?,
                    addr1 = row["addr1"] as String?,
                    addr2 = row["addr2"] as String?,
                    useYn = YNEnum.valueOf(row["use_yn"] as String),
                    creator = row["creator"] as String,
                    createDtime = row["create_dtime"] as LocalDateTime,
                    updater = row["updater"] as String,
                    updateDtime = row["update_dtime"] as LocalDateTime
                )
            }
            .asFlow()
    }

    private fun Sort.toSortFields(): List<org.jooq.SortField<*>> {
        return this.map { order ->
            val fieldName = when (order.property) {
                "deptLvl" -> CCO_DEPT.DEPT_LVL.name
                "sortOrder" -> CCO_DEPT.SORT_ORDER.name
                "deptNm" -> CCO_DEPT.DEPT_NM.name
                else -> order.property
            }
            val field = CCO_DEPT.field(fieldName)
            if (field != null) {
                if (order.isAscending) field.asc() else field.desc()
            } else {
                null
            }
        }.filterNotNull().toList()
    }

    override fun findBy(param: DepartmentSearchParam, sort: Sort): Flow<Department> {
        val conditions = mutableListOf<org.jooq.Condition>()
        param.deptNm?.let { conditions.add(CCO_DEPT.DEPT_NM.likeIgnoreCase("%${it.trim()}%")) }
        param.useYn?.let { conditions.add(CCO_DEPT.USE_YN.eq(it.name)) }

        val query = dslContext.selectFrom(CCO_DEPT)
            .where(conditions)
            .orderBy(sort.toSortFields())

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement.fetch()
            .all()
            .map { row ->
                Department(
                    deptCd = row["dept_cd"] as String,
                    upDeptCd = row["up_dept_cd"] as String?,
                    deptNm = row["dept_nm"] as String,
                    deptAbbrNm = row["dept_abbr_nm"] as String?,
                    deptEngNm = row["dept_eng_nm"] as String?,
                    deptEngAbbrNm = row["dept_eng_abbr_nm"] as String?,
                    deptLvl = row["dept_lvl"] as Int,
                    sortOrder = row["sort_order"] as Int,
                    deptheadId = row["depthead_id"] as String?,
                    deptTypeCd = row["dept_type_cd"] as String,
                    locDivCd = row["loc_div_cd"] as String?,
                    deptOpenDt = row["dept_open_dt"] as LocalDate?,
                    deptCloseDt = row["dept_close_dt"] as LocalDate?,
                    telNo = row["tel_no"] as String?,
                    faxNo = row["fax_no"] as String?,
                    zipcd = row["zipcd"] as String?,
                    addr1 = row["addr1"] as String?,
                    addr2 = row["addr2"] as String?,
                    useYn = YNEnum.valueOf(row["use_yn"] as String),
                    creator = row["creator"] as String,
                    createDtime = row["create_dtime"] as LocalDateTime,
                    updater = row["updater"] as String,
                    updateDtime = row["update_dtime"] as LocalDateTime
                )
            }
            .asFlow()
    }

    override fun findDescendants(departmentId: String): Flow<Department> {
        val descendants = DSL.name("descendants")
        val d = CCO_DEPT.`as`("d")
        val desc = CCO_DEPT.`as`(descendants)

        val anchor = dslContext.select(*CCO_DEPT.fields())
            .from(CCO_DEPT)
            .where(CCO_DEPT.DEPT_CD.eq(departmentId))

        val recursivePart = dslContext.select(*d.fields())
            .from(d)
            .join(desc).on(d.UP_DEPT_CD.eq(desc.DEPT_CD))

        val query = dslContext.withRecursive(descendants).`as`(
            anchor.unionAll(recursivePart)
        )
        .selectDistinct(*desc.fields())
        .from(descendants)

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement.fetch()
            .all()
            .map { row ->
                Department(
                    deptCd = row["dept_cd"] as String,
                    upDeptCd = row["up_dept_cd"] as String?,
                    deptNm = row["dept_nm"] as String,
                    deptAbbrNm = row["dept_abbr_nm"] as String?,
                    deptEngNm = row["dept_eng_nm"] as String?,
                    deptEngAbbrNm = row["dept_eng_abbr_nm"] as String?,
                    deptLvl = row["dept_lvl"] as Int,
                    sortOrder = row["sort_order"] as Int,
                    deptheadId = row["depthead_id"] as String?,
                    deptTypeCd = row["dept_type_cd"] as String,
                    locDivCd = row["loc_div_cd"] as String?,
                    deptOpenDt = row["dept_open_dt"] as LocalDate?,
                    deptCloseDt = row["dept_close_dt"] as LocalDate?,
                    telNo = row["tel_no"] as String?,
                    faxNo = row["fax_no"] as String?,
                    zipcd = row["zipcd"] as String?,
                    addr1 = row["addr1"] as String?,
                    addr2 = row["addr2"] as String?,
                    useYn = YNEnum.valueOf(row["use_yn"] as String),
                    creator = row["creator"] as String,
                    createDtime = row["create_dtime"] as LocalDateTime,
                    updater = row["updater"] as String,
                    updateDtime = row["update_dtime"] as LocalDateTime
                )
            }
            .asFlow()
    }
}
