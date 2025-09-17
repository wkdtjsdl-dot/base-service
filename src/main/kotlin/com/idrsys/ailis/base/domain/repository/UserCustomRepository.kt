package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.application.dto.request.UserSearchCommand
import com.idrsys.ailis.base.domain.model.User
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Pageable

interface UserCustomRepository {

    suspend fun save(user: User): User

    suspend fun findById(userId: String): User?

    suspend fun existsById(userId: String): Boolean

    fun findByUserNm(userNm: String): Flow<User>

    fun findByDeptCd(deptCd: String): Flow<User>

    fun findByEmailAddr(emailAddr: String): Flow<User>

    suspend fun existsByUserId(userId: String): Boolean

    suspend fun existsByEmailAddr(emailAddr: String): Boolean

    fun findAll(command: UserSearchCommand, pageable: Pageable): Flow<User>
}
