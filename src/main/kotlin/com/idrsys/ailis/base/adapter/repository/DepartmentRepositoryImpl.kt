package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.ailis.base.domain.repository.DepartmentCustomRepository
import com.idrsys.ailis.base.generated.jooq.tables.CcoDept.CCO_DEPT
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactive.awaitSingle
import org.jooq.DSLContext
import org.jooq.impl.DSL
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.data.r2dbc.core.update
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.stereotype.Repository
import org.springframework.r2dbc.core.DatabaseClient
import java.time.OffsetDateTime
import reactor.core.publisher.Mono
import java.time.LocalDate
import java.time.ZonedDateTime

@Repository
interface DepartmentDataRepository : CoroutineCrudRepository<Department, String>

@Repository
class DepartmentRepositoryImpl(
    private val r2dbcEntityTemplate: R2dbcEntityTemplate,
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
                CCO_DEPT.DEL_YN,
                CCO_DEPT.CREATER,
                CCO_DEPT.CREATE_DTIME,
                CCO_DEPT.UPDATER,
                CCO_DEPT.UPDATE_DTIME
            )
            .from(CCO_DEPT)
            .where(CCO_DEPT.DEL_YN.eq(DSL.param("delYn", "N")))

        return databaseClient.sql(query.sql)
            .bind("delYn", "N")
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
                    useYn = row["use_yn"] as String,
                    delYn = row["del_yn"] as String,
                    creater = row["creater"] as String,
                    createDtime = (row["create_dtime"] as OffsetDateTime).toZonedDateTime(),
                    updater = row["updater"] as String,
                    updateDtime = (row["update_dtime"] as OffsetDateTime).toZonedDateTime()
                )
            }
            .asFlow()
    }

    override suspend fun save(department: Department): Department {
        return if (department.isNew) {
            r2dbcEntityTemplate.insert(department).awaitSingle()
        } else {
            r2dbcEntityTemplate.update(department).awaitSingle()
        }
    }

    override suspend fun findById(deptCd: String): Department? {
        // TODO: Not yet implemented
        throw UnsupportedOperationException("Not yet implemented")
    }

    override suspend fun existsById(deptCd: String): Boolean {
        return departmentDataRepository.existsById(deptCd)
    }
}