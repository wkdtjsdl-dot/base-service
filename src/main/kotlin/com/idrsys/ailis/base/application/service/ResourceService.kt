package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.response.ResourceAuthorityResponse
import com.idrsys.ailis.base.application.usecase.ResourceQueryUseCase
import com.idrsys.ailis.base.domain.repository.ResourceCustomRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.springframework.http.HttpMethod
import org.springframework.stereotype.Service

@Service
class ResourceService(
    private val resourceRepository: ResourceCustomRepository
) : ResourceQueryUseCase {

    override fun getResourceAuthorities(resourceType: String): Flow<ResourceAuthorityResponse> {
        return resourceRepository.findResourceAuthoritiesWithConditions(resourceType)
            .map { resource ->
                ResourceAuthorityResponse(
                    resourceUrl = resource.path,
                    method = resource.method?.let { parseHttpMethod(it) },
                    depth = resource.depth,
                    authorities = parseAuthorities(resource.authCd)
                )
            }
    }

    private fun parseHttpMethod(method: String): HttpMethod? {
        return try {
            HttpMethod.valueOf(method.uppercase())
        } catch (e: IllegalArgumentException) {
            null
        }
    }

    private fun parseAuthorities(authCd: String): Set<String> {
        return if (authCd.isBlank()) {
            emptySet()
        } else {
            authCd.split(",")
                .map { it.trim() }
                .filter { it.isNotEmpty() }
                .toSet()
        }
    }
}
