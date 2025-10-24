package com.idrsys.ailis.base.application.required.repository

import com.idrsys.ailis.base.application.dto.request.resource.ResourceSearchParam
import com.idrsys.ailis.base.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface ResourceCustomRepository {
    fun findResourceAuthoritiesWithConditions(resourceTypeCd: String): Flow<Resource>

    suspend fun findById(resourceId: Long): Resource?

    suspend fun existsById(resourceId: Long): Boolean

    fun findByResourceTypeCd(resourceTypeCd: String): Flow<Resource>

    fun findByPathLike(path: String): Flow<Resource>

    suspend fun save(resource: Resource): Resource

    fun searchResources(param: ResourceSearchParam): Flow<Resource>
}
