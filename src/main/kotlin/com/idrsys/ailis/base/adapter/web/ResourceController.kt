package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.ResourceCreateCommand
import com.idrsys.ailis.base.application.usecase.ResourceCreateUseCase
import com.idrsys.ailis.base.application.usecase.ResourceQueryUseCase
import com.idrsys.ailis.base.domain.model.Resource
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import com.idrsys.web.annotation.JwtAuthorization
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/resources")
@Tag(name = "ResourceController", description = "리소스 Controller")
class ResourceController(
    private val resourceQueryUseCase: ResourceQueryUseCase,
    private val resourceCreateUseCase: ResourceCreateUseCase
) {
    @GetMapping
    @Operation(summary = "getResource", description = "리소스 목록 조회")
    fun getResource(@JwtAuthorization auth: AuthenticationAdmin): List<String> {
        return listOf()
    }

    @PostMapping
    @Operation(summary = "createResource", description = "리소스 생성")
    suspend fun createResource(@RequestBody command: ResourceCreateCommand, @JwtAuthorization auth: AuthenticationAdmin): Resource {
        return resourceCreateUseCase.createResource(command, auth)
    }
}
