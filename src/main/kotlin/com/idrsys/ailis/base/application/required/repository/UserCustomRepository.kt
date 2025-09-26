package com.idrsys.ailis.base.application.required.repository

import com.idrsys.ailis.base.application.dto.request.UserSearchParam
import com.idrsys.ailis.base.application.dto.response.UserResponse
import com.idrsys.ailis.base.domain.model.User
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable

interface UserCustomRepository {

    suspend fun save(user: User): User

    suspend fun findById(userId: String): User?

    suspend fun existsById(userId: String): Boolean

    fun findByUserNm(userNm: String): Flow<User>

    suspend fun findPageByDeptCd(deptCd: String, pageable: Pageable): Page<User>

    suspend fun findPageByDeptCdIn(deptCd: List<String>, pageable: Pageable): Page<User>

    fun findByEmailAddr(emailAddr: String): Flow<User>

    suspend fun existsByUserId(userId: String): Boolean

    suspend fun existsByEmailAddr(emailAddr: String): Boolean

    fun findAll(searchParam: UserSearchParam, pageable: Pageable): Flow<UserResponse>
}
