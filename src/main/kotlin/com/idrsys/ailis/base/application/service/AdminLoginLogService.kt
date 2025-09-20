package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.AdminLoginLogCommand
import com.idrsys.ailis.base.application.usecase.AdminLoginLogUseCase
import com.idrsys.ailis.base.domain.model.LoginLog
import com.idrsys.ailis.base.domain.repository.LoginLogCustomRepository
import com.idrsys.ailis.base.domain.vo.AuditVo
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import java.time.ZonedDateTime

@Service
class AdminLoginLogService(
    private val loginLogRepository: LoginLogCustomRepository
) : AdminLoginLogUseCase {

    @Transactional(readOnly = false)
    override suspend fun saveAdminLoginLog(command: AdminLoginLogCommand) {
        val loginLog = LoginLog(
            userId = command.adminId,
            deptNm = null,
            userNm = null,
            accessIpAddr = command.accessIp,
            macAddr = null,
            loginDtime = command.loginDtm,
            logoutDtime = null,
            creater = command.adminId,
            createDtime = ZonedDateTime.now(),
            updater = command.adminId,
            updateDtime = ZonedDateTime.now()
        )

        loginLogRepository.save(loginLog)
    }
}
