package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.response.UserResponse

interface UserUseCase {
    suspend fun getUserById(userId: String): UserResponse
    suspend fun incrementLoginFailNum(adminId: String): UserResponse
    suspend fun clearLoginFailNum(adminId: String): UserResponse
}
