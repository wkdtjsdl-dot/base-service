package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.ResourceCreateCommand
import com.idrsys.ailis.base.application.dto.request.resource.ResourceSearchParam
import com.idrsys.ailis.base.application.dto.response.ResourceAuthorityResponse
import com.idrsys.ailis.base.domain.model.Resource
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import kotlinx.coroutines.flow.Flow

interface ResourceUseCase {
    fun getResourceAuthorities(resourceType: String): Flow<ResourceAuthorityResponse>
    suspend fun createResource(command: ResourceCreateCommand, authUser: AuthenticationAdmin): Resource
    fun searchResources(param: ResourceSearchParam): Flow<Resource>
}
