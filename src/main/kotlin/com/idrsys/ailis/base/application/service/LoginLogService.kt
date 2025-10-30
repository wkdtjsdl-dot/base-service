package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.userlog.LoginLogCommand
import com.idrsys.ailis.base.application.dto.request.userlog.LoginLogSearchParam
import com.idrsys.ailis.base.application.dto.response.LoginLogResponse
import com.idrsys.ailis.base.application.required.repository.LoginLogCustomRepository
import com.idrsys.ailis.base.application.usecase.LoginLogUseCase
import com.idrsys.ailis.base.domain.model.LoginLog
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class LoginLogService(
    private val loginLogRepository: LoginLogCustomRepository
) : LoginLogUseCase {

    override suspend fun searchLoginLogs(searchParam: LoginLogSearchParam, pageable: Pageable): Page<LoginLogResponse> {
        return loginLogRepository.findBySearchParam(searchParam, pageable)
    }

    override suspend fun searchLoginLogsByUserId(userId: String, searchParam: LoginLogSearchParam, pageable: Pageable): Page<LoginLogResponse> {
        return loginLogRepository.findAllByUserId(userId, searchParam, pageable)
    }

    override suspend fun registerLoginLog(command: LoginLogCommand): LoginLog {
        val newLoginLog = LoginLog(
            userId = command.reqUser,
            deptNm = null,
            userNm = null,
            accessIpAddr = command.accessIpAddr,
            macAddr = null,
            loginDtime = command.timestamp,
            logoutDtime = null,
            creator = command.reqUser,
            createDtime = command.timestamp,
            updater = command.reqUser,
            updateDtime = command.timestamp
        ).apply { setAsNew() }

        return loginLogRepository.save(newLoginLog)
    }

}
