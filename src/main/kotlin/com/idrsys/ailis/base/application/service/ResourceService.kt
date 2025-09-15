package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.response.ResourceAuthorityResponse
import com.idrsys.ailis.base.application.usecase.ResourceQueryUseCase
import com.idrsys.ailis.base.domain.enums.ResourceMethodEnum
import com.idrsys.ailis.base.domain.repository.ResourceCustomRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.springframework.http.HttpMethod
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ResourceService(
    private val resourceRepository: ResourceCustomRepository
) : ResourceQueryUseCase {

    @Transactional(readOnly = true)
    override fun getResourceAuthorities(resourceType: String): Flow<ResourceAuthorityResponse> {
        return resourceRepository.findResourceAuthoritiesWithConditions(resourceType)
            .map { resource ->
                ResourceAuthorityResponse(
                    resourceUrl = resource.path,
                    method = resource.method?.let { ResourceMethodEnum.valueOf(it.uppercase()) },
                    depth = resource.depth,
                    authorities = parseAuthorities(resource.authCd)
                )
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
