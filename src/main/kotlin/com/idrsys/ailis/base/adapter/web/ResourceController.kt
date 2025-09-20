package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.ResourceCreateCommand
import com.idrsys.ailis.base.application.usecase.ResourceCreateUseCase
import com.idrsys.ailis.base.application.usecase.ResourceQueryUseCase
import com.idrsys.ailis.base.domain.model.Resource
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import com.idrsys.web.annotation.JwtAuthorization
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/resources")
class ResourceController(
    private val resourceQueryUseCase: ResourceQueryUseCase,
    private val resourceCreateUseCase: ResourceCreateUseCase
) {
    @GetMapping
    fun getResource(@JwtAuthorization auth: AuthenticationAdmin): List<String> {
        return listOf()
    }

    @PostMapping
    suspend fun createResource(@RequestBody command: ResourceCreateCommand, @JwtAuthorization auth: AuthenticationAdmin): Resource {
        return resourceCreateUseCase.createResource(command, auth)
    }
}
