package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.ResourceCreateCommand
import com.idrsys.ailis.base.application.dto.request.resource.ResourceSearchParam
import com.idrsys.ailis.base.application.usecase.ResourceUseCase
import com.idrsys.ailis.base.domain.model.Resource
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import com.idrsys.web.annotation.JwtAuthorization
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import kotlinx.coroutines.flow.Flow
import org.springdoc.core.annotations.ParameterObject
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/resources")
@Tag(name = "ResourceController", description = "리소스 Controller")
class ResourceController(
    private val resourceUseCase: ResourceUseCase,
) {
    @GetMapping
    @Operation(summary = "getResource", description = "리소스 목록 조회")
    fun getResource(@JwtAuthorization auth: AuthenticationAdmin): List<String> {
        return listOf()
    }

    @PostMapping
    @Operation(summary = "createResource", description = "리소스 생성")
    suspend fun createResource(@RequestBody command: ResourceCreateCommand, @JwtAuthorization auth: AuthenticationAdmin): Resource {
        return resourceUseCase.createResource(command, auth)
    }

    @GetMapping("/search")
    @Operation(summary = "searchResourcesAsList", description = "리소스 목록 팝업 리스트 조회")
    fun searchResourcesAsList(
        @ParameterObject param: ResourceSearchParam
    ): Flow<Resource> {
        return resourceUseCase.searchResources(param)
    }
}
