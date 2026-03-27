package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.adapter.external.KtCommunisApiClient
import com.idrsys.ailis.base.application.dto.request.sms.SmsSendRequest
import com.idrsys.ailis.base.application.required.repository.SmsLogCustomRepository
import com.idrsys.ailis.base.application.usecase.SmsUseCase
import com.idrsys.ailis.base.domain.model.SmsLog
import org.springframework.stereotype.Service
import java.time.LocalDate
import java.time.LocalDateTime

@Service
class SmsService(
    private val ktCommunisApiClient: KtCommunisApiClient,
    private val smsLogCustomRepository: SmsLogCustomRepository
) : SmsUseCase {

    override suspend fun sendSms(request: SmsSendRequest) {
        val now = LocalDateTime.now()
        val creator = request.creator ?: "system"
        val tstReqDt = request.tstReqDt?.let { runCatching { LocalDate.parse(it) }.getOrNull() }
        val tstReqNo = request.tstReqNo?.toLongOrNull()
        val smsMsg = request.messageInfo.content.take(100)

        var sendSuccYn = true
        var errMsg: String? = null

        try {
            ktCommunisApiClient.send(request)
        } catch (e: Exception) {
            sendSuccYn = false
            errMsg = e.message
            throw e
        } finally {
            request.receiveList.forEach { receiver ->
                runCatching {
                    smsLogCustomRepository.save(
                        SmsLog(
                            smsSendNo = request.messageInfo.callbackNum,
                            smsRecvNo = receiver.receiveNum,
                            smsMsg = smsMsg,
                            tstReqDt = tstReqDt,
                            tstReqNo = tstReqNo,
                            patNm = request.patNm,
                            custCd = request.custCd,
                            custNm = request.custNm,
                            sendSuccYn = sendSuccYn,
                            errMsg = errMsg,
                            userKey = null,
                            creator = creator,
                            createDtime = now,
                            updater = creator,
                            updateDtime = now
                        )
                    )
                }
            }
        }
    }
}
