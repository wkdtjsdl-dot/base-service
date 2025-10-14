package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.response.UserResponse
import com.idrsys.ailis.base.application.usecase.UserUseCase
import com.idrsys.ailis.base.application.required.repository.UserCustomRepository
import com.idrsys.ailis.base.shared.exception.NotFoundException
import com.idrsys.ailis.base.shared.mapper.CcoUserMapper
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class UserService(
    private val userRepository: UserCustomRepository,
    private val ccoUserMapper: CcoUserMapper
) : UserUseCase {
    override suspend fun getUserById(userId: String): UserResponse {
        val rec = userRepository.findById(userId) ?: throw NotFoundException(userId)
        return ccoUserMapper.toResponse(rec)
    }
    @Transactional(readOnly = false)
    override suspend fun incrementLoginFailNum(adminId: String): UserResponse {
        val rec = userRepository.incrementLoginFailNum(adminId, 5) ?: throw NotFoundException(adminId)
        return ccoUserMapper.toResponse(rec)
    }

    @Transactional(readOnly = false)
    override suspend fun clearLoginFailNum(adminId: String): UserResponse {
        val rec = userRepository.clearLoginFailNum(adminId) ?: throw NotFoundException(adminId)
        return ccoUserMapper.toResponse(rec)
    }
}
