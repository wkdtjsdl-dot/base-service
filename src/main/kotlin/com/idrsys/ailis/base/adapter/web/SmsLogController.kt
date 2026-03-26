package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.sms.SmsLogSearchParam
import com.idrsys.ailis.base.application.dto.response.SmsLogResponse
import com.idrsys.ailis.base.application.usecase.SmsLogUseCase
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springdoc.core.annotations.ParameterObject
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.web.PageableDefault
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/base")
@Tag(name = "SmsLogController", description = "SMS 발송로그 Controller")
class SmsLogController(
    private val smsLogUseCase: SmsLogUseCase
) {

    @GetMapping("/sms-logs")
    @Operation(summary = "searchSmsLogs", description = "SMS 발송로그 목록 조회")
    suspend fun searchSmsLogs(
        @ParameterObject param: SmsLogSearchParam,
        @PageableDefault(page = 0, size = 15) pageable: Pageable
    ): Page<SmsLogResponse> {
        return smsLogUseCase.searchSmsLogs(param, pageable)
    }
}
