package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.actionlog.ActionLogRegisterCommand
import com.idrsys.ailis.base.application.usecase.ActionLogUseCase
import com.idrsys.ailis.base.domain.model.ActionLog
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import com.idrsys.web.annotation.JwtAuthorization
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/inner")
@Tag(name = "ActionLogInnerController", description = "활동로그 내부 Controller")
class ActionLogInnerController(
    private val actionLogUseCase: ActionLogUseCase
) {

    @PostMapping("/action-logs")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "registerActionLog", description = "활동로그 등록")
    suspend fun registerActionLog(
        @RequestBody command: ActionLogRegisterCommand,
        @JwtAuthorization auth: AuthenticationAdmin
    ): ActionLog {
        return actionLogUseCase.registerActionLog(command, auth.adminId)
    }
}
