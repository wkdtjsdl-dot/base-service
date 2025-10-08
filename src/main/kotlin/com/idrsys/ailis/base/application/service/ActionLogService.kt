package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.actionlog.ActionLogCommand
import com.idrsys.ailis.base.application.required.repository.ActionLogCustomRepository
import com.idrsys.ailis.base.application.usecase.ActionLogUseCase
import com.idrsys.ailis.base.domain.model.ActionLog
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ActionLogService(
    private val actionLogRepository: ActionLogCustomRepository
) : ActionLogUseCase {

    @Transactional(readOnly = false)
    override suspend fun saveActionLog(command: ActionLogCommand) {
        val actionLog = ActionLog(
            programPath = command.pageUrl,
            apiUrl = command.requestUrl,
            apiMethod = command.apiMethod,
            reqParam = command.reqParam,
            accessIpAddr = command.accessIpAddr,
            creator = command.reqUser,
            createDtime = command.timestamp
        )

        actionLogRepository.save(actionLog)
    }
}
