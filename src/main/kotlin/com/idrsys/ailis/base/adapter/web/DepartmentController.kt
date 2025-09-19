package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.AuthenticationAdmin
import com.idrsys.ailis.base.application.dto.response.DepartmentResponse
import com.idrsys.ailis.base.application.usecase.DepartmentUseCase
import kotlinx.coroutines.flow.Flow
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import com.idrsys.ailis.base.application.dto.request.DepartmentRegisterCommand
import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.web.annotation.JwtAuthorization
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.ResponseStatus

@RestController
@RequestMapping("/api/departments")
@Tag(name = "DeparetmentController", description = "부서 Controller" )
class DepartmentController(
    private val departmentUseCase: DepartmentUseCase
) {

    @GetMapping
    @Operation(summary = "findAllDepartments", description = "부서 목록 조회")
    suspend fun findAllDepartments(
    ): Flow<DepartmentResponse> {
        return departmentUseCase.findAll()
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "registerDepartment", description = "부서 등록")
    suspend fun registerDepartment(
        @RequestBody command: DepartmentRegisterCommand,
        @JwtAuthorization @Parameter(hidden = true) auth: AuthenticationAdmin
    ): Department {
        return departmentUseCase.registerDepartment(command, auth.adminId)
    }
}