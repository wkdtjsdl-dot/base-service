package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.user.UserRegisterCommand
import com.idrsys.ailis.base.application.dto.request.user.UserSearchParam
import com.idrsys.ailis.base.application.dto.response.UserResponse
import com.idrsys.ailis.base.domain.model.User
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Pageable

interface UserUseCase {
    suspend fun getUserList(searchParam: UserSearchParam, pageable: Pageable): Flow<UserResponse>
    suspend fun registerUser(command: UserRegisterCommand, creator: String): User
    suspend fun incrementLoginFailNum(adminId: String): User
    suspend fun clearLoginFailNum(adminId: String): User
}
