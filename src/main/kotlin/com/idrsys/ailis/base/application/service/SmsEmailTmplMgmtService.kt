package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.smsEmailTmplMgmt.SmsEmailTmplMgmtSearchParam
import com.idrsys.ailis.base.application.dto.response.SmsEmailTmplMgmtResponse
import com.idrsys.ailis.base.application.required.repository.SmsEmailTmplMgmtRepository
import com.idrsys.ailis.base.application.usecase.SmsEmailTmplMgmtUseCase
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class SmsEmailTmplMgmtService(
    private val smsEmailTmplMgmtRepository: SmsEmailTmplMgmtRepository
) : SmsEmailTmplMgmtUseCase {

    override suspend fun findAll(param: SmsEmailTmplMgmtSearchParam, pageable: Pageable): Page<SmsEmailTmplMgmtResponse> {
        val content = smsEmailTmplMgmtRepository.findAll(param, pageable)
            .map {
                SmsEmailTmplMgmtResponse(
                    tmplId = it.tmplId,
                    tmplDivCd = it.tmplDivCd,
                    tmplTitle = it.tmplTitle,
                    tmplCont = it.tmplCont,
                    useYn = it.useYn,
                    creator = it.creator,
                    createDtime = it.createDtime,
                    updater = it.updater,
                    updateDtime = it.updateDtime
                )
            }.toList()
        val total = smsEmailTmplMgmtRepository.count()
        return PageImpl(content, pageable, total)
    }
}
