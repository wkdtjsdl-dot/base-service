package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.user.AdminLoginLogCommand
import com.idrsys.ailis.base.application.usecase.AdminLoginLogUseCase
import com.idrsys.ailis.base.domain.model.LoginLog
import com.idrsys.ailis.base.application.required.repository.LoginLogCustomRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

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
            creator = command.adminId,
            createDtime = LocalDateTime.now(),
            updater = command.adminId,
            updateDtime = LocalDateTime.now()
        )

        loginLogRepository.save(loginLog)
    }
}
