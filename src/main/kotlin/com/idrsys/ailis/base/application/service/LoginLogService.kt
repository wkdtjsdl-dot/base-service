package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.userlog.LoginLogRegisterCommand
import com.idrsys.ailis.base.application.dto.request.userlog.LoginLogSearchParam
import com.idrsys.ailis.base.application.dto.response.userlog.LoginLogResponse
import com.idrsys.ailis.base.application.required.repository.LoginLogCustomRepository
import com.idrsys.ailis.base.application.usecase.LoginLogUseCase
import com.idrsys.ailis.base.domain.model.LoginLog
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class LoginLogService(
    private val loginLogRepository: LoginLogCustomRepository
) : LoginLogUseCase {

    override suspend fun searchLoginLogs(searchParam: LoginLogSearchParam, pageable: Pageable, userId: String): Page<LoginLogResponse> {
        return loginLogRepository.findBySearchParam(searchParam, pageable, userId)
    }

    override suspend fun registerLoginLog(command: LoginLogRegisterCommand, creator: String): LoginLog {
        val now = LocalDateTime.now()

        val newLoginLog = LoginLog(
            userId = command.userId,
            deptNm = command.deptNm,
            userNm = command.userNm,
            accessIpAddr = command.accessIpAddr,
            macAddr = command.macAddr,
            loginDtime = command.loginDtime,
            logoutDtime = command.logoutDtime,
            creator = creator,
            createDtime = now,
            updater = creator,
            updateDtime = now
        ).apply { setAsNew() }

        return loginLogRepository.save(newLoginLog)
    }

}
