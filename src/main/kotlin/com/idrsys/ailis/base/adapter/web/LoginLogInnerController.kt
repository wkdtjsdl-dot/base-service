package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.userlog.LoginLogCommand
import com.idrsys.ailis.base.application.usecase.LoginLogUseCase
import com.idrsys.ailis.base.domain.model.LoginLog
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/inner")
@Tag(name = "LoginLogInnerController", description = "로그인 로그 내부 Controller")
class LoginLogInnerController(
    private val loginLogUseCase: LoginLogUseCase
) {

    @PostMapping("/users/login-succ")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "registerLoginLog", description = "접속로그 등록")
    suspend fun registerLoginLog(
        @RequestBody command: LoginLogCommand,
    ): LoginLog {
        return loginLogUseCase.registerLoginLog(command)
    }
}
