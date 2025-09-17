package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.ailis.base.domain.repository.DepartmentCustomRepository
import com.idrsys.ailis.base.generated.jooq.tables.CcoDept.CCO_DEPT
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import org.jooq.DSLContext
import org.jooq.impl.DSL
import org.springframework.data.repository.Repository
import org.springframework.r2dbc.core.DatabaseClient
import java.time.OffsetDateTime
import reactor.core.publisher.Mono
import java.time.LocalDate

@org.springframework.stereotype.Repository
interface DepartmentDataRepository : Repository<Department, String>, DepartmentCustomRepository

class DepartmentRepositoryImpl(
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
                CCO_DEPT.DEL_YN,
                CCO_DEPT.CREATER,
                CCO_DEPT.CREATE_DTIME,
                CCO_DEPT.UPDATER,
                CCO_DEPT.UPDATE_DTIME
            )
            .from(CCO_DEPT)
            .where(CCO_DEPT.DEL_YN.eq(DSL.param("delYn", "N")))
            .orderBy(CCO_DEPT.SORT_ORDER.asc())

        return databaseClient.sql(query.sql)
            .bind("delYn", "N")
            .fetch()
            .all()
            .map { row ->
                val deptTypeCdValue = row["dept_type_cd"]
                println("DEBUG: dept_type_cd raw value: $deptTypeCdValue (Type: ${deptTypeCdValue?.javaClass?.name})")
                println("DEBUG: Full row map: $row")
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
                    useYn = row["use_yn"] as String,
                    delYn = row["del_yn"] as String,
                    creater = row["creater"] as String,
                    createDtime = row["create_dtime"] as OffsetDateTime,
                    updater = row["updater"] as String,
                    updateDtime = row["update_dtime"] as OffsetDateTime
                )
            }
            .asFlow()
    }

    override fun save(department: Department): Mono<Department> {

        val query = dslContext.insertInto(CCO_DEPT)
            .set(CCO_DEPT.DEPT_CD, department.deptCd)
            .set(CCO_DEPT.UP_DEPT_CD, department.upDeptCd ?: "")
            .set(CCO_DEPT.DEPT_NM, department.deptNm)
            .set(CCO_DEPT.DEPT_ABBR_NM, department.deptAbbrNm ?: "")
            .set(CCO_DEPT.DEPT_ENG_NM, department.deptEngNm ?: "")
            .set(CCO_DEPT.DEPT_ENG_ABBR_NM, department.deptEngAbbrNm ?: "")
            .set(CCO_DEPT.DEPT_LVL, department.deptLvl)
            .set(CCO_DEPT.SORT_ORDER, department.sortOrder)
            .set(CCO_DEPT.DEPTHEAD_ID, department.deptheadId ?: "")
            .set(CCO_DEPT.DEPT_TYPE_CD, department.deptTypeCd)
            .set(CCO_DEPT.LOC_DIV_CD, department.locDivCd ?: "")
            .set(CCO_DEPT.DEPT_OPEN_DT, department.deptOpenDt)
            .set(CCO_DEPT.DEPT_CLOSE_DT, department.deptCloseDt)
            .set(CCO_DEPT.TEL_NO, department.telNo ?: "")
            .set(CCO_DEPT.FAX_NO, department.faxNo ?: "")
            .set(CCO_DEPT.ZIPCD, department.zipcd ?: "")
            .set(CCO_DEPT.ADDR1, department.addr1 ?: "")
            .set(CCO_DEPT.ADDR2, department.addr2 ?: "")
            .set(CCO_DEPT.USE_YN, department.useYn)
            .set(CCO_DEPT.DEL_YN, department.delYn)
            .set(CCO_DEPT.CREATER, department.creater)
            .set(CCO_DEPT.CREATE_DTIME, department.createDtime)
            .set(CCO_DEPT.UPDATER, department.updater)
            .set(CCO_DEPT.UPDATE_DTIME, department.updateDtime)
            .returning() // Return the inserted record

        var executeSpec = databaseClient.sql(query.sql)
//        query.bindValues.forEachIndexed { index, value ->
//            executeSpec = executeSpec.bind(index, value)
//        }
        query.bindValues.forEachIndexed { index, value ->
            executeSpec = if (value != null) {
                executeSpec.bind(index, value)
            } else {
                // If value is null, we know it must be one of the date fields.
                executeSpec.bindNull(index, LocalDate::class.java)
            }
        }

        return executeSpec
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
                    useYn = row["use_yn"] as String,
                    delYn = row["del_yn"] as String,
                    creater = row["creater"] as String,
                    createDtime = row["create_dtime"] as OffsetDateTime,
                    updater = row["updater"] as String,
                    updateDtime = row["update_dtime"] as OffsetDateTime
                )
            }
            .one()
    }

    override suspend fun findById(deptCd: String): Department? {
        // TODO: Not yet implemented
        throw UnsupportedOperationException("Not yet implemented")
    }
}