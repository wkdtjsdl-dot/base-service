package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.smsEmailTmplMgmt.SmsEmailTmplMgmtSearchParam
import com.idrsys.ailis.base.application.dto.response.SmsEmailTmplMgmtResponse
import com.idrsys.ailis.base.application.usecase.SmsEmailTmplMgmtUseCase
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
@RequestMapping("/api/templates")
@Tag(name = "SmsEmailTmplMgmtController", description = "SMS 이메일 템플릿 Controller" )
class SmsEmailTmplMgmtController(
    private val smsEmailTmplMgmtUseCase: SmsEmailTmplMgmtUseCase
) {
    @GetMapping
    @Operation(summary = "findAll", description = "SMS 이메일 템플릿 목록 조회")
    suspend fun findAllSmsEmailTmplMgmt(
        @ParameterObject param: SmsEmailTmplMgmtSearchParam,
        @PageableDefault(page = 0, size = 15) pageable: Pageable
    ): Page<SmsEmailTmplMgmtResponse> {
        return smsEmailTmplMgmtUseCase.findAll(param,pageable)
    }

}
