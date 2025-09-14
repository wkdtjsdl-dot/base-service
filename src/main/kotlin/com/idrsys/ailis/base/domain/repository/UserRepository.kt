package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.domain.model.User
import kotlinx.coroutines.flow.Flow
import org.springframework.data.repository.Repository

interface UserRepository : Repository<User, String> {
    
    suspend fun save(user: User): User
    
    suspend fun findById(userId: String): User?
    
    fun findAll(): Flow<User>
    
    suspend fun deleteById(userId: String)
    
    suspend fun existsById(userId: String): Boolean
    
    fun findByUserNm(userNm: String): Flow<User>
    
    fun findByDeptCd(deptCd: String): Flow<User>
    
    fun findByEmailAddr(emailAddr: String): Flow<User>
    
    suspend fun existsByUserId(userId: String): Boolean
    
    suspend fun existsByEmailAddr(emailAddr: String): Boolean
}