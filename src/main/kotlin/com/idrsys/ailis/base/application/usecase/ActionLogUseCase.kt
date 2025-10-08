package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.actionlog.ActionLogCommand

interface ActionLogUseCase {
    suspend fun saveActionLog(command: ActionLogCommand)
}
