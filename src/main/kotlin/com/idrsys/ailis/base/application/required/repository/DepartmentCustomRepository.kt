package com.idrsys.ailis.base.application.required.repository

import com.idrsys.ailis.base.domain.model.Department
import kotlinx.coroutines.flow.Flow
import reactor.core.publisher.Mono

interface DepartmentCustomRepository {

    suspend fun save(department: Department): Department

    suspend fun findById(deptCd: String): Department?

    suspend fun existsById(userId: String): Boolean

    fun findAll(): Flow<Department>
}
