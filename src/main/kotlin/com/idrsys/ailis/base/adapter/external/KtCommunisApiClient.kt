package com.idrsys.ailis.base.adapter.external

import com.idrsys.ailis.base.application.dto.request.sms.SmsSendRequest
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.MediaType
import org.springframework.stereotype.Component
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.awaitBodilessEntity

@Component
class KtCommunisApiClient(
    webClientBuilder: WebClient.Builder,
    @Value("\${kt.communis.api.url}") private val apiUrl: String,
    @Value("\${kt.communis.api.authorization}") private val authorization: String
) {
    private val client = webClientBuilder.build()

    suspend fun send(request: SmsSendRequest) {
        client.post()
            .uri(apiUrl)
            .header("Authorization", authorization)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .retrieve()
            .awaitBodilessEntity()
    }
}
