package com.idrsys.ailis.base.application.required.repository

import com.idrsys.ailis.base.application.dto.request.user.UserSearchParam
import com.idrsys.ailis.base.domain.model.User
import org.springframework.data.domain.Pageable

interface UserCustomRepository {

    suspend fun save(user: User): User

    suspend fun findById(userId: String): User?

    suspend fun existsById(userId: String): Boolean

    suspend fun countUsers(searchParam: UserSearchParam): Long

    suspend fun findUsers(searchParam: UserSearchParam, pageable: Pageable): List<User>
}

