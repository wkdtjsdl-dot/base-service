package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.adapter.persistence.mapper.toDepartment
import com.idrsys.ailis.base.adapter.persistence.mapper.toDepartmentWithDeptTypes
import com.idrsys.ailis.base.application.dto.query.DepartmentQuery
import com.idrsys.ailis.base.adapter.persistence.mapper.toDepartmentType
import com.idrsys.ailis.base.application.dto.request.department.DepartmentAutoSearchParam
import com.idrsys.ailis.base.application.dto.request.department.DepartmentSearchParam
import com.idrsys.ailis.base.application.dto.request.department.DepartmentSimpleSearchParam
import com.idrsys.ailis.base.application.dto.response.DeptAutoCompleteResponse
import com.idrsys.ailis.base.application.required.repository.DepartmentCustomRepository
import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.ailis.base.generated.jooq.Tables.CCO_DEPT_TYPE
import com.idrsys.ailis.base.generated.jooq.tables.CcoDept.CCO_DEPT
import com.idrsys.ailis.base.generated.jooq.tables.CcoDeptType.CCO_DEPT_TYPE
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactive.awaitFirstOrNull
import org.jooq.Condition
import org.jooq.DSLContext
import org.jooq.impl.DSL
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository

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
            .map { row, _ -> row.toDepartment() }
            .all()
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
            return emptyFlow()
        }
        val query = dslContext.selectFrom(CCO_DEPT)
            .where(CCO_DEPT.DEPT_CD.`in`(deptCds))

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement
            .map { row, _ -> row.toDepartment() }
            .all()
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

        return statement
            .map { row, _ -> row.toDepartment() }
            .all()
            .asFlow()
    }

    override fun findBy(param: DepartmentSearchParam): Flow<Department> {
        val conditions = mutableListOf<Condition>(CCO_DEPT.USE_YN.isTrue)
        param.deptCd?.takeIf { it.isNotBlank() }?.let { conditions.add(CCO_DEPT.DEPT_CD.likeIgnoreCase("%${it.trim()}%")) }
        param.deptNm?.takeIf { it.isNotBlank() }?.let { conditions.add(CCO_DEPT.DEPT_NM.likeIgnoreCase("%${it.trim()}%")) }
        param.deptTypeCd?.takeIf { it.isNotBlank() }?.let {
            conditions.add(CCO_DEPT.DEPT_TYPE_CD.eq(it))
            conditions.add(CCO_DEPT.DEPT_LVL.eq(4)) // 영업소레벨 //TODO
        }

        val query = dslContext.selectFrom(CCO_DEPT)
            .where(conditions)
            .orderBy(CCO_DEPT.DEPT_LVL.asc(), CCO_DEPT.SORT_ORDER.asc())

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement
            .map { row, _ -> row.toDepartment() }
            .all()
            .asFlow()
    }

    override fun findByDeptTypeCd(deptTypeCd: String): Flow<Department> {
        val query = dslContext.selectFrom(CCO_DEPT)
            .where(CCO_DEPT.DEPT_TYPE_CD.eq(deptTypeCd))
            .and(CCO_DEPT.USE_YN.isTrue)
            .orderBy(CCO_DEPT.DEPT_LVL.asc(), CCO_DEPT.SORT_ORDER.asc())

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement
            .map { row, _ -> row.toDepartment() }
            .all()
            .asFlow()
    }

    override fun findBy(param: DepartmentSimpleSearchParam): Flow<Department> {
        val conditions = mutableListOf<Condition>(CCO_DEPT.USE_YN.isTrue)
        param.deptCd?.takeIf { it.isNotBlank() }?.let { conditions.add(CCO_DEPT.DEPT_CD.likeIgnoreCase("%${it.trim()}%")) }
        param.deptNm?.takeIf { it.isNotBlank() }?.let { conditions.add(CCO_DEPT.DEPT_NM.likeIgnoreCase("%${it.trim()}%")) }
        if (param.deptTypeCd == "DT_TS") {
            conditions.add(CCO_DEPT.TST_DEPT_YN.isTrue)
        } else {
        param.deptTypeCd?.takeIf { it.isNotBlank() }?.let {
            conditions.add(CCO_DEPT.DEPT_TYPE_CD.eq(it))
        }
        }
        if (param.deptLvls.isNotEmpty()) {
            conditions.add(CCO_DEPT.DEPT_LVL.`in`(param.deptLvls))
        }
        param.upDeptCd?.takeIf { it.isNotBlank() }?.let {
            conditions.add(CCO_DEPT.UP_DEPT_CD.eq(it))
        }
        val query = dslContext.selectFrom(CCO_DEPT)
            .where(conditions)
            .orderBy(CCO_DEPT.DEPT_LVL.asc(), CCO_DEPT.SORT_ORDER.asc())

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement
            .map { row, _ -> row.toDepartment() }
            .all()
            .asFlow()
    }

    override suspend fun findByKeywordForAutoComplete(param: DepartmentAutoSearchParam): List<DeptAutoCompleteResponse> {
        val conditions = mutableListOf<Condition>(CCO_DEPT.USE_YN.isTrue)
        param.deptCd?.takeIf { it.isNotBlank() }?.let { conditions.add(CCO_DEPT.DEPT_CD.likeIgnoreCase("%${it.trim()}%")) }
        param.deptNm?.takeIf { it.isNotBlank() }?.let { conditions.add(CCO_DEPT.DEPT_NM.likeIgnoreCase("%${it.trim()}%")) }
        if (param.deptTypeCd == "DT_TS") {
            conditions.add(CCO_DEPT.TST_DEPT_YN.isTrue)
        } else {
            param.deptTypeCd?.takeIf { it.isNotBlank() }?.let {
                conditions.add(CCO_DEPT.DEPT_TYPE_CD.eq(it))
            }
        }
        if (param.deptLvls.isNotEmpty()) {
            conditions.add(CCO_DEPT.DEPT_LVL.`in`(param.deptLvls))
        }
        param.upDeptCd?.takeIf { it.isNotBlank() }?.let {
            conditions.add(CCO_DEPT.UP_DEPT_CD.eq(it))
        }
        param.keyword?.takeIf { it.isNotBlank() } ?.let { conditions.add(CCO_DEPT.DEPT_CD.likeIgnoreCase("%$it%").or(CCO_DEPT.DEPT_NM.likeIgnoreCase("%$it%"))) } ?: return emptyList()


        val query = dslContext
            .select(
                CCO_DEPT.DEPT_CD,
                CCO_DEPT.DEPT_NM
            )
            .from(CCO_DEPT)
            .where(conditions)
            .orderBy(CCO_DEPT.DEPT_CD.asc())

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement
            .map { row, _ ->
                DeptAutoCompleteResponse(
                    deptCd = row.get("dept_cd", String::class.java) ?: "",
                    deptNm = row.get("dept_nm", String::class.java) ?: ""
                )
            }
            .all()
            .collectList()
            .awaitFirstOrNull() ?: emptyList()
    }

    override suspend fun findByIdWithDeptTypes(deptCd: String): DepartmentQuery? {
        // 1. Department 기본 정보 조회
        val deptQuery = dslContext
            .selectFrom(CCO_DEPT)
            .where(CCO_DEPT.DEPT_CD.eq(deptCd))

        var deptStatement = databaseClient.sql(deptQuery.sql)
        deptQuery.bindValues.forEachIndexed { index, value ->
            deptStatement = deptStatement.bind(index, value!!)
        }

        val department = deptStatement
            .map { row, _ -> row.toDepartment() }
            .one()
            .awaitFirstOrNull() ?: return null

        // 2. DeptType 코드 리스트 조회
        val deptTypesQuery = dslContext
            .select(CCO_DEPT_TYPE.DEPT_TYPE_CD)
            .from(CCO_DEPT_TYPE)
            .where(CCO_DEPT_TYPE.DEPT_CD.eq(deptCd))
            .and(CCO_DEPT_TYPE.USE_YN.isTrue)
            .orderBy(CCO_DEPT_TYPE.DEPT_TYPE_CD.asc())

        var deptTypesStatement = databaseClient.sql(deptTypesQuery.sql)
        deptTypesQuery.bindValues.forEachIndexed { index, value ->
            deptTypesStatement = deptTypesStatement.bind(index, value!!)
        }

        val deptTypeCodes = deptTypesStatement
            .map { row, _ -> row.get("dept_type_cd", String::class.java) ?: "" }
            .all()
            .collectList()
            .awaitFirstOrNull() ?: emptyList()

        // 3. Department + DeptTypes 조합
        return department.toDepartmentWithDeptTypes(deptTypeCodes)
    }
}
