package com.idrsys.ailis.base.application.required.repository

import com.idrsys.ailis.base.domain.model.LoginLog
import kotlinx.coroutines.flow.Flow

interface LoginLogCustomRepository {

    suspend fun save(loginLog: LoginLog): LoginLog

    suspend fun findById(loginLogId: Long): LoginLog?

    fun findAll(): Flow<LoginLog>

    fun findByUserId(userId: String): Flow<LoginLog>

    fun findByUserIdOrderByLoginDtimeDesc(userId: String): Flow<LoginLog>
}
