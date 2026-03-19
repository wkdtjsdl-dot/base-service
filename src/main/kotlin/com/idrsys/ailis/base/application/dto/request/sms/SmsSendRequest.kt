package com.idrsys.ailis.base.application.dto.request.sms

data class SmsSendRequest(
    val notificationTags: List<String>? = null,
    val receiveList: List<SmsReceiver>,
    val messageInfo: SmsMessageInfo
)

data class SmsReceiver(
    val receiveNum: String,
    val param: Map<String, String>
)

data class SmsMessageInfo(
    val msgKind: String,
    val content: String,
    val callbackNum: String
)
