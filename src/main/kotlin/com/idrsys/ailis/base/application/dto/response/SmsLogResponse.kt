package com.idrsys.ailis.base.application.dto.response

import java.time.LocalDate
import java.time.LocalDateTime

data class SmsLogResponse(
    val smLogId: String?,
    val smsSendNo: String,
    val smsRecvNo: String,
    val smsMsg: String?,
    val tstReqDt: LocalDate?,
    val tstReqNo: Long?,
    val patNm: String?,
    val custCd: String?,
    val custNm: String?,
    val sendSuccYn: Boolean,
    val errMsg: String?,
    val createDtime: LocalDateTime,
)
