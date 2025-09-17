package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.DepartmentCreateRequest
import com.idrsys.ailis.base.application.dto.response.DepartmentResponse
import kotlinx.coroutines.flow.Flow
import reactor.core.publisher.Mono

interface DepartmentsUseCase {
    fun findAll(): Flow<DepartmentResponse>
    fun create(request: DepartmentCreateRequest): Mono<DepartmentResponse>
}
