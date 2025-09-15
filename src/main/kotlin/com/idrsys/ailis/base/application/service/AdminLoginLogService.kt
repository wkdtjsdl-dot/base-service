package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.AdminLoginLogCommand
import com.idrsys.ailis.base.application.usecase.AdminLoginLogUseCase
import com.idrsys.ailis.base.domain.model.LoginLog
import com.idrsys.ailis.base.domain.repository.LoginLogCustomRepository
import com.idrsys.ailis.base.domain.vo.AuditVo
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.time.ZonedDateTime

@Service
class AdminLoginLogService(
    private val loginLogRepository: LoginLogCustomRepository
) : AdminLoginLogUseCase {

    override suspend fun saveAdminLoginLog(command: AdminLoginLogCommand) {
        val loginLog = LoginLog(
            userId = command.adminId,
            deptNm = null,
            userNm = null,
            accessIpAddr = command.accessIp,
            macAddr = null,
            loginDtime = command.loginDtm,
            logoutDtime = null,
            auditInfo = AuditVo(
                creater = command.adminId,
                createDtime = ZonedDateTime.now(),
                updater = command.adminId,
                updateDtime = ZonedDateTime.now()
            )
        )

        loginLogRepository.save(loginLog)
    }
}
