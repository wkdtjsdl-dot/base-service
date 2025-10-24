package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.ResourceCreateCommand
import com.idrsys.ailis.base.application.dto.request.resource.ResourceSearchParam
import com.idrsys.ailis.base.application.dto.response.ResourceAuthorityResponse
import com.idrsys.ailis.base.application.required.repository.ResourceCustomRepository
import com.idrsys.ailis.base.application.usecase.ResourceUseCase
import com.idrsys.ailis.base.domain.enums.ResourceMethodEnum
import com.idrsys.ailis.base.domain.model.Resource
import com.idrsys.ailis.base.shared.mapper.ResourceMapper
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional(readOnly = true)
class ResourceService(
    private val resourceRepository: ResourceCustomRepository,
    private val resourceMapper: ResourceMapper,
) : ResourceUseCase {

    override fun getResourceAuthorities(resourceType: String): Flow<ResourceAuthorityResponse> {
        return resourceRepository.findResourceAuthoritiesWithConditions(resourceType)
            .map { resource ->
                ResourceAuthorityResponse(
                    resourceUrl = resource.path,
                    method = resource.method?.let { ResourceMethodEnum.valueOf(it.uppercase()) },
                    depth = resource.depth,
                    authorities = resource.authCd.split(",").map { it.trim() }.toSet()
                )
                }
            }

    @Transactional(readOnly = false)
    override suspend fun createResource(command: ResourceCreateCommand, authUser: AuthenticationAdmin): Resource {
        val resource = resourceMapper.toDomain(command, authUser.adminId, LocalDateTime.now())
        return resourceRepository.save(resource)
    }

    override fun searchResources(param: ResourceSearchParam): Flow<Resource> {
        return resourceRepository.searchResources(param)
    }


}
