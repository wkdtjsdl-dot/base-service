package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.UserSearchCommand
import com.idrsys.ailis.base.application.usecase.UserQueryUseCase
import com.idrsys.ailis.base.domain.model.User
import com.idrsys.ailis.base.domain.repository.UserCustomRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.buffer
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class UserQueryService(
    private val userRepository: UserCustomRepository
) : UserQueryUseCase {

    override suspend fun getUserList(command: UserSearchCommand, pageable: Pageable): Flow<User> {
        return userRepository.findAll(command, pageable)
            .buffer(pageable.pageSize)

    }
}
