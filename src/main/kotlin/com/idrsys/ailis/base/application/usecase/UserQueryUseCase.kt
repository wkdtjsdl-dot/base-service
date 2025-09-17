package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.UserSearchCommand
import com.idrsys.ailis.base.domain.model.User
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Pageable

interface UserQueryUseCase {

    suspend fun getUserList(command: UserSearchCommand, pageable: Pageable): Flow<User>

}