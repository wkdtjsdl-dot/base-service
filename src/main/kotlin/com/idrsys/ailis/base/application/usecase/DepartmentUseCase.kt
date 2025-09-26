package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.DepartmentSearchParam
import com.idrsys.ailis.base.application.dto.request.DepartmentRegisterCommand
import com.idrsys.ailis.base.application.dto.request.DepartmentUpdateCommand
import com.idrsys.ailis.base.application.dto.response.DepartmentDetailResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentTreeResponse
import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.ailis.base.application.dto.response.UserResponse
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort

interface DepartmentUseCase {
    suspend fun findAll(): Flow<DepartmentResponse>
    suspend fun findAllAsTree(param: DepartmentSearchParam, sort: Sort): List<DepartmentTreeResponse>
    suspend fun registerDepartment(command: DepartmentRegisterCommand, creator: String): Department
    suspend fun updateDepartment(departmentId: String, command: DepartmentUpdateCommand, updater: String): Department
    suspend fun findDepartmentById(departmentId: String): DepartmentDetailResponse
    suspend fun deleteDepartment(departmentId: String, updater: String)
    suspend fun getUsersByDepartment(departmentId: String, pageable: Pageable): Flow<UserResponse>
}
