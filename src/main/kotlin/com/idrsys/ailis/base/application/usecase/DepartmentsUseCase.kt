package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.DepartmentRegisterCommand
import com.idrsys.ailis.base.application.dto.response.DepartmentResponse
import com.idrsys.ailis.base.domain.model.Department
import kotlinx.coroutines.flow.Flow

interface DepartmentUseCase {
    suspend fun findAll(): Flow<DepartmentResponse>
    suspend fun registerDepartment(command: DepartmentRegisterCommand, creator: String): Department
}
