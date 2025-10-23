package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.actionlog.ActionLogRegisterCommand
import com.idrsys.ailis.base.application.dto.request.actionlog.ActionLogSearchParam
import com.idrsys.ailis.base.application.dto.response.actionlog.ActionLogResponse
import com.idrsys.ailis.base.application.required.repository.ActionLogCustomRepository
import com.idrsys.ailis.base.application.usecase.ActionLogUseCase
import com.idrsys.ailis.base.domain.model.ActionLog
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class ActionLogService(
    private val actionLogRepository: ActionLogCustomRepository
) : ActionLogUseCase {

    override suspend fun searchActionLogs(searchParam: ActionLogSearchParam, pageable: Pageable, userId: String): Page<ActionLogResponse> {
        return actionLogRepository.findBySearchParam(searchParam, pageable, userId)
    }

    @Transactional(readOnly = false)
    override suspend fun registerActionLog(command: ActionLogRegisterCommand, creator: String): ActionLog {
        val now = LocalDateTime.now()

        val newActionLog = ActionLog(
            menuId = command.menuId,
            programId = command.programId,
            programPath = command.programPath,
            apiUrl = command.apiUrl,
            apiMethod = command.apiMethod,
            reqParam = command.reqParam,
            accessIpAddr = command.accessIpAddr,
            accessMacAddr = command.accessMacAddr,
            evntCont = command.evntCont,
            downFileNm = command.downFileNm,
            creator = creator,
            createDtime = now,
            updater = creator,
            updateDtime = now
        ).apply { setAsNew() }

        return actionLogRepository.save(newActionLog)
    }
}
