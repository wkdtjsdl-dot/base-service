package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.adapter.external.KtCommunisApiClient
import com.idrsys.ailis.base.application.dto.request.sms.SmsSendRequest
import com.idrsys.ailis.base.application.usecase.SmsUseCase
import org.springframework.stereotype.Service

@Service
class SmsService(
    private val ktCommunisApiClient: KtCommunisApiClient
) : SmsUseCase {

    override suspend fun sendSms(request: SmsSendRequest) {
        ktCommunisApiClient.send(request)
    }
}
