package com.idrsys.ailis.base.application.required.repository

import com.idrsys.ailis.base.domain.model.ActionLog

interface ActionLogCustomRepository {

    suspend fun save(actionLog: ActionLog): ActionLog
}
