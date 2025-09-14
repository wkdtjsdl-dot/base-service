package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.domain.model.Resource
import kotlinx.coroutines.flow.Flow
import org.springframework.data.repository.Repository

interface ResourceRepository : Repository<Resource, Long> {
    
    suspend fun save(resource: Resource): Resource
    
    suspend fun findById(resourceId: Long): Resource?
    
    fun findAll(): Flow<Resource>
    
    suspend fun deleteById(resourceId: Long)
    
    suspend fun existsById(resourceId: Long): Boolean
    
    fun findByResourceTypeCd(resourceTypeCd: String): Flow<Resource>
    
    fun findByAuthCd(authCd: String): Flow<Resource>
    
    fun findByResourceNm(resourceNm: String): Flow<Resource>
    
    fun findByPath(path: String): Flow<Resource>
    
    suspend fun existsByPath(path: String): Boolean
}