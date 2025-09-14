package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.domain.model.LoginLog
import kotlinx.coroutines.flow.Flow
import org.springframework.data.repository.Repository
import java.time.LocalDateTime

interface LoginLogRepository : Repository<LoginLog, Long> {
    
    suspend fun save(loginLog: LoginLog): LoginLog
    
    suspend fun findById(loginLogId: Long): LoginLog?
    
    fun findAll(): Flow<LoginLog>
    
    suspend fun existsById(loginLogId: Long): Boolean
    
    fun findByUserId(userId: String): Flow<LoginLog>
    
    fun findByUserIdAndLogoutDtimeIsNull(userId: String): Flow<LoginLog>
    
    fun findByUserIdOrderByLoginDtimeDesc(userId: String): Flow<LoginLog>
    
    fun findByLoginDtimeBetween(startDtime: LocalDateTime, endDtime: LocalDateTime): Flow<LoginLog>
    
    suspend fun findTopByUserIdOrderByLoginDtimeDesc(userId: String): LoginLog?
}