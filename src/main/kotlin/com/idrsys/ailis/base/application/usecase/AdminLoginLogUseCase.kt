package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.user.AdminLoginLogCommand
import com.idrsys.ailis.base.domain.model.LoginLog

interface AdminLoginLogUseCase {
    suspend fun saveAdminLoginLog(command: AdminLoginLogCommand)
}
