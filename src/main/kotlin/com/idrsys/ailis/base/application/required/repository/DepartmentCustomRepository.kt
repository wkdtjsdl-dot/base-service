package com.idrsys.ailis.base.application.required.repository

import com.idrsys.ailis.base.application.dto.request.DepartmentSearchParam
import com.idrsys.ailis.base.domain.model.Department
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Sort
import reactor.core.publisher.Mono

interface DepartmentCustomRepository {

    suspend fun save(department: Department): Department

    suspend fun findById(deptCd: String): Department?

    suspend fun existsById(userId: String): Boolean

    fun findAll(): Flow<Department>

    fun findForTree(param: DepartmentSearchParam, sort: Sort): Flow<Department>

    fun findBy(param: DepartmentSearchParam, sort: Sort): Flow<Department>

    fun findDescendants(departmentId: String): Flow<Department>
}
