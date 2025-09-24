package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.DepartmentRegisterCommand
import com.idrsys.ailis.base.application.dto.request.DepartmentUpdateCommand
import com.idrsys.ailis.base.application.dto.response.DepartmentDetailResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentTreeNode
import com.idrsys.ailis.base.domain.model.Department
import kotlinx.coroutines.flow.Flow

interface DepartmentUseCase {
    suspend fun findAll(): Flow<DepartmentResponse>
    suspend fun findAllAsTree(): List<DepartmentTreeNode>
    suspend fun registerDepartment(command: DepartmentRegisterCommand, creator: String): Department
    suspend fun updateDepartment(departmentId: String, command: DepartmentUpdateCommand, updater: String): Department
    suspend fun findDepartmentById(departmentId: String): DepartmentDetailResponse
    suspend fun deleteDepartment(departmentId: String, updater: String)
}
