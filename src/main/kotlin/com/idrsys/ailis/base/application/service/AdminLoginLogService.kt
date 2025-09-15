package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.AdminLoginLogCommand
import com.idrsys.ailis.base.application.usecase.AdminLoginLogUseCase
import com.idrsys.ailis.base.domain.model.LoginLog
import com.idrsys.ailis.base.domain.repository.LoginLogCustomRepository
import com.idrsys.ailis.base.domain.vo.AuditVo
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class AdminLoginLogService(
    private val loginLogRepository: LoginLogCustomRepository
) : AdminLoginLogUseCase {

    override suspend fun saveAdminLoginLog(command: AdminLoginLogCommand) {
        val loginLog = LoginLog(
            userId = command.adminId,
            deptNm = command.deptNm,
            userNm = command.userNm,
            accessIpAddr = command.accessIpAddr,
            macAddr = command.macAddr,
            loginDtime = command.loginDtime ?: LocalDateTime.now(),
            logoutDtime = null,
            auditInfo = AuditVo(
                creater = command.adminId,
                createDtime = LocalDateTime.now(),
                updater = command.adminId,
                updateDtime = LocalDateTime.now()
            )
        )

        loginLogRepository.save(loginLog)
    }
}
