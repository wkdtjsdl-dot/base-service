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
import java.time.LocalDateTime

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
        val now = LocalDateTime.now()

        val newLoginLog = LoginLog(
            userId = command.userId,
            deptNm = command.deptNm,
            userNm = command.userNm,
            accessIpAddr = command.accessIpAddr,
            macAddr = command.macAddr,
            loginDtime = command.loginDtime,
            logoutDtime = command.logoutDtime,
            creator = command.userId, // command.userId를 creator로 사용
            createDtime = now,
            updater = command.userId, // command.userId를 updater로 사용
            updateDtime = now
        ).apply { setAsNew() }

        return loginLogRepository.save(newLoginLog)
    }

}
