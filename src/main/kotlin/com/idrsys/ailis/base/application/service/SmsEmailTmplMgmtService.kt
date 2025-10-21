package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.smsEmailTmplMgmt.SmsEmailTmplMgmtSearchParam
import com.idrsys.ailis.base.application.dto.response.SmsEmailTmplMgmtResponse
import com.idrsys.ailis.base.application.required.repository.SmsEmailTmplMgmtRepository
import com.idrsys.ailis.base.application.usecase.SmsEmailTmplMgmtUseCase
import com.idrsys.ailis.base.shared.exception.NotFoundException
import com.idrsys.ailis.base.application.dto.request.smsEmailTmplMgmt.SmsEmailTmplMgmtCommand
import com.idrsys.ailis.base.application.dto.request.smsEmailTmplMgmt.SmsEmailTmplMgmtUpdateCommand
import com.idrsys.ailis.base.domain.model.SmsEmailTmplMgmt
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.LocalDateTime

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

    override suspend fun findById(tmplId: Long): SmsEmailTmplMgmtResponse {
        val smsEmailTmplMgmt = smsEmailTmplMgmtRepository.findById(tmplId)
            ?: throw NotFoundException("SMS/이메일 템플릿을 찾을 수 없습니다: $tmplId")

        return SmsEmailTmplMgmtResponse(
            tmplId = smsEmailTmplMgmt.tmplId,
            tmplDivCd = smsEmailTmplMgmt.tmplDivCd,
            tmplTitle = smsEmailTmplMgmt.tmplTitle,
            tmplCont = smsEmailTmplMgmt.tmplCont,
            useYn = smsEmailTmplMgmt.useYn,
            creator = smsEmailTmplMgmt.creator,
            createDtime = smsEmailTmplMgmt.createDtime,
            updater = smsEmailTmplMgmt.updater,
            updateDtime = smsEmailTmplMgmt.updateDtime
        )
    }

    override suspend fun registerSmsEmailTmplMgmt(command: SmsEmailTmplMgmtCommand, creator: String): SmsEmailTmplMgmt {
        val now = LocalDateTime.now()
        val newTemplate = SmsEmailTmplMgmt(
            tmplId = 0, // db 자동생성
            tmplDivCd = command.tmplDivCd,
            tmplTitle = command.tmplTitle,
            tmplCont = command.tmplCont,
            useYn = command.useYn,
            creator = creator,
            createDtime = now,
            updater = creator,
            updateDtime = now
        ).apply { setAsNew() }

        return smsEmailTmplMgmtRepository.save(newTemplate)
    }

    override suspend fun updateSmsEmailTmplMgmt(tmplId: Long, command: SmsEmailTmplMgmtUpdateCommand, updater: String): SmsEmailTmplMgmt {
        val smsEmailTmplMgmt = smsEmailTmplMgmtRepository.findById(tmplId)
            ?: throw NotFoundException("SMS/이메일 템플릿을 찾을 수 없습니다: $tmplId")

        smsEmailTmplMgmt.update(command, updater)

        return smsEmailTmplMgmtRepository.save(smsEmailTmplMgmt)
    }

    override suspend fun deleteSmsEmailTmplMgmt(tmplId: Long, updater: String) {
        smsEmailTmplMgmtRepository.findById(tmplId)
            ?: throw NotFoundException("SMS/이메일 템플릿을 찾을 수 없습니다: $tmplId")

        smsEmailTmplMgmtRepository.deleteById(tmplId)
    }
}
