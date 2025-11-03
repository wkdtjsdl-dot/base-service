package com.idrsys.ailis.base.application.required.repository

import com.idrsys.ailis.base.application.dto.request.user.UserMenuAuthSearchParam
import com.idrsys.ailis.base.application.dto.response.UserMenuAuthResponse
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Pageable

interface UserMenuAuthCustomRepository {
    suspend fun countUserMenuAuthorizations(searchParam: UserMenuAuthSearchParam): Long
    fun findUserMenuAuthorizations(searchParam: UserMenuAuthSearchParam, pageable: Pageable): Flow<UserMenuAuthResponse>
}
