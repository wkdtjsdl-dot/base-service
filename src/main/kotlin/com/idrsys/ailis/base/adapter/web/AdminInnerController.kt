package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.AdminLoginLogCommand
import com.idrsys.ailis.base.application.dto.response.AdminInfoResponse
import com.idrsys.ailis.base.application.dto.response.UserDetailsResponse
import com.idrsys.ailis.base.application.usecase.AdminLoginLogUseCase
import com.idrsys.ailis.base.application.usecase.AdminQueryUseCase
import com.idrsys.ailis.base.domain.model.LoginLog
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/inner/admin")
class AdminInnerController(
    private val adminLoginLogUseCase: AdminLoginLogUseCase,
    private val adminQueryUseCase: AdminQueryUseCase
) {

    @PostMapping("/login-succ")
    @ResponseStatus(HttpStatus.OK)
    suspend fun insertLoginLog(@RequestBody loginLog: AdminLoginLogCommand) {
        adminLoginLogUseCase.saveAdminLoginLog(loginLog)
    }

    @GetMapping("/authinfo")
    suspend fun findByUsername(@RequestParam username: String): UserDetailsResponse {
        return adminQueryUseCase.getAdminAuthInfo(username)
    }

    @GetMapping("/info")
    suspend fun getAdminInfo(@RequestParam adminId: String): AdminInfoResponse {
        return adminQueryUseCase.getAdminInfo(adminId)
    }
}
