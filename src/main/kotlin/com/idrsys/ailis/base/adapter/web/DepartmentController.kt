package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.response.DepartmentResponse
import com.idrsys.ailis.base.application.usecase.DepartmentsUseCase
import kotlinx.coroutines.flow.Flow
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import com.idrsys.ailis.base.application.dto.request.DepartmentCreateRequest
import org.springframework.web.bind.annotation.RequestBody
import reactor.core.publisher.Mono

@RestController
@RequestMapping("/api/departments")
class DepartmentController(
    private val departmentsUseCase: DepartmentsUseCase
) {

    @GetMapping
    fun findAllDepartments(): Flow<DepartmentResponse> {
        return departmentsUseCase.findAll()
    }

    @PostMapping
    fun createDepartment(@RequestBody request: DepartmentCreateRequest): Mono<DepartmentResponse> {
        return departmentsUseCase.create(request)
    }
}
