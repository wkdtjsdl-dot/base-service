package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.domain.model.Department
import kotlinx.coroutines.flow.Flow
import reactor.core.publisher.Mono

interface DepartmentCustomRepository {

    fun save(department: Department): Mono<Department>

    suspend fun findById(deptCd: String): Department?

    fun findAll(): Flow<Department>
}