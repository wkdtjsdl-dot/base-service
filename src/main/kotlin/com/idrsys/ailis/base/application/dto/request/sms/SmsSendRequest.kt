package com.idrsys.ailis.base.application.dto.request.sms

data class SmsSendRequest(
    val tstReqDt: String? = null,
    val tstReqNo: String? = null,
    val patNm: String? = null,
    val custCd: String? = null,
    val custNm: String? = null,
    val creator: String? = null,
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
