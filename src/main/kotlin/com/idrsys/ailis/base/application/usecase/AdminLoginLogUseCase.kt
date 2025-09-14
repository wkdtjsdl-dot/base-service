package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.AdminLoginLogCommand

interface AdminLoginLogUseCase {
    suspend fun saveAdminLoginLog(command: AdminLoginLogCommand)
}