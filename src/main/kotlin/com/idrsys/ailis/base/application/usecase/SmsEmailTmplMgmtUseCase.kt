package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.smsEmailTmplMgmt.SmsEmailTmplMgmtSearchParam
import com.idrsys.ailis.base.application.dto.response.SmsEmailTmplMgmtResponse
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable

interface SmsEmailTmplMgmtUseCase {
    suspend fun findAll(param: SmsEmailTmplMgmtSearchParam, pageable: Pageable): Page<SmsEmailTmplMgmtResponse>
}
