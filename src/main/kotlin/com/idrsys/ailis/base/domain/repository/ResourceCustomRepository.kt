package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface ResourceCustomRepository {
    fun findResourceAuthoritiesWithConditions(resourceType: String): Flow<Resource>
}
