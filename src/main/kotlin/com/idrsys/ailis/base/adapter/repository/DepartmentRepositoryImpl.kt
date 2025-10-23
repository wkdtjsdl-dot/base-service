package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.dto.request.department.DepartmentSearchParam
import com.idrsys.ailis.base.application.required.repository.DepartmentCustomRepository
import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.ailis.base.generated.jooq.tables.CcoDept.CCO_DEPT
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import org.jooq.Condition
import org.jooq.DSLContext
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
            .select(*CCO_DEPT.fields())
            .from(CCO_DEPT)
            .where(CCO_DEPT.USE_YN.isTrue)

        return databaseClient.sql(query.sql)
            .fetch()
            .all()
            .map { row -> toDepartment(row) }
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

    override fun findAllByIdIn(deptCds: List<String>): Flow<Department> {
        if (deptCds.isEmpty()) {
            return kotlinx.coroutines.flow.emptyFlow()
        }
        val query = dslContext.selectFrom(CCO_DEPT)
            .where(CCO_DEPT.DEPT_CD.`in`(deptCds))

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement.fetch()
            .all()
            .map { row -> toDepartment(row) }
            .asFlow()
    }

    override fun findForTree(): Flow<Department> {
        val query = dslContext.selectFrom(CCO_DEPT)
            .where(CCO_DEPT.USE_YN.isTrue)
            .orderBy(CCO_DEPT.DEPT_LVL.asc(), CCO_DEPT.SORT_ORDER.asc())

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement.fetch()
            .all()
            .map { row -> toDepartment(row) }
            .asFlow()
    }

    override fun findBy(param: DepartmentSearchParam): Flow<Department> {
        val conditions = mutableListOf<Condition>(CCO_DEPT.USE_YN.isTrue)
        param.deptCd?.let { conditions.add(CCO_DEPT.DEPT_CD.likeIgnoreCase("%${it.trim()}%")) }
        param.deptNm?.let { conditions.add(CCO_DEPT.DEPT_NM.likeIgnoreCase("%${it.trim()}%")) }

        val query = dslContext.selectFrom(CCO_DEPT)
            .where(conditions)
            .orderBy(CCO_DEPT.DEPT_LVL.asc(), CCO_DEPT.SORT_ORDER.asc())

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement.fetch()
            .all()
            .map { row -> toDepartment(row) }
            .asFlow()
    }

    private fun toDepartment(row: Map<String, Any>): Department {
        return Department(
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
            useYn = row["use_yn"] as Boolean,
            creator = row["creator"] as String,
            createDtime = row["create_dtime"] as LocalDateTime,
            updater = row["updater"] as String,
            updateDtime = row["update_dtime"] as LocalDateTime
        )
    }
}
