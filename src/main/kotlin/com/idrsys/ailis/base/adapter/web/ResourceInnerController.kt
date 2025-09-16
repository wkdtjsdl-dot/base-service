package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.response.ResourceAuthorityResponse
import com.idrsys.ailis.base.application.usecase.ResourceQueryUseCase
import kotlinx.coroutines.flow.Flow
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/inner/resources")
class ResourceInnerController(
    private val resourceQueryUseCase: ResourceQueryUseCase
) {

    @GetMapping("/entry/all")
    fun getResourceAuthorities(
        @RequestParam resourceType: String
    ): Flow<ResourceAuthorityResponse> {
        return resourceQueryUseCase.getResourceAuthorities(resourceType)
    }
}
