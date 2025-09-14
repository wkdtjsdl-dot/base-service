package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.domain.model.RoleAuthMapping
import kotlinx.coroutines.flow.Flow
import org.springframework.data.repository.Repository

interface RoleAuthMappingRepository : Repository<RoleAuthMapping, Long> {
    
    suspend fun save(roleAuthMapping: RoleAuthMapping): RoleAuthMapping
    
    suspend fun findById(roleAuthMpgId: Long): RoleAuthMapping?
    
    fun findAll(): Flow<RoleAuthMapping>
    
    suspend fun deleteById(roleAuthMpgId: Long)
    
    suspend fun existsById(roleAuthMpgId: Long): Boolean
    
    fun findByRoleCd(roleCd: String): Flow<RoleAuthMapping>
    
    fun findByRoleTypeCd(roleTypeCd: String): Flow<RoleAuthMapping>
    
    fun findByRoleDivCd(roleDivCd: String): Flow<RoleAuthMapping>
    
    suspend fun findByRoleCdAndRoleTypeCd(roleCd: String, roleTypeCd: String): RoleAuthMapping?
    
    suspend fun existsByRoleCd(roleCd: String): Boolean
}