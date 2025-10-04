package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.response.ResourceAuthorityResponse
import kotlinx.coroutines.flow.Flow

interface ResourceQueryUseCase {
    fun getResourceAuthorities(resourceType: String): Flow<ResourceAuthorityResponse>
}
