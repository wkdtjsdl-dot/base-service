package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.actionlog.ActionLogCommand
import com.idrsys.ailis.base.application.usecase.ActionLogUseCase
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

    @PostMapping("/action-log")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "saveActionLog", description = "활동로그 저장")
    suspend fun saveActionLog(@RequestBody command: ActionLogCommand) {
        actionLogUseCase.saveActionLog(command)
    }
}
