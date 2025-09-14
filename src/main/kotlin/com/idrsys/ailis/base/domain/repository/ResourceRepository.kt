package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface ResourceRepository {
    fun findResourceAuthoritiesWithConditions(resourceType: String): Flow<Resource>
}
