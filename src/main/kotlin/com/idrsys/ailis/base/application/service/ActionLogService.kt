package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.actionlog.ActionLogCommand
import com.idrsys.ailis.base.application.dto.request.actionlog.ActionLogSearchParam
import com.idrsys.ailis.base.application.dto.response.ActionLogResponse
import com.idrsys.ailis.base.application.required.repository.ActionLogCustomRepository
import com.idrsys.ailis.base.application.usecase.ActionLogUseCase
import com.idrsys.ailis.base.domain.model.ActionLog
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ActionLogService(
    private val actionLogRepository: ActionLogCustomRepository
) : ActionLogUseCase {

    override suspend fun searchActionLogs(searchParam: ActionLogSearchParam, pageable: Pageable): Page<ActionLogResponse> {
        return actionLogRepository.findBySearchParam(searchParam, pageable)
    }

    @Transactional(readOnly = false)
    override suspend fun registerActionLog(command: ActionLogCommand): ActionLog {
        val newActionLog = ActionLog(
            menuId = null,
            programId = null,
            programPath = command.requestUrl,
            apiUrl = command.pageUrl,
            apiMethod = command.apiMethod,
            reqParam = command.reqParam,
            accessIpAddr = command.accessIpAddr,
            accessMacAddr = null,
            evntCont = null,
            downFileNm = null,
            creator = command.reqUser,
            createDtime = command.timestamp
        ).apply { setAsNew() }

        return actionLogRepository.save(newActionLog)
    }
}
