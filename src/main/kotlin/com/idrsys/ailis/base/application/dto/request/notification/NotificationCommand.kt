package com.idrsys.ailis.base.application.dto.request.notification

import java.time.LocalDateTime

data class NotificationRegisterCommand(
    val userId: String,
    val ntcnType: String,
    val ntcnTitle: String,
    val ntcnCont: String,
    val ntcnLink: String? = null,
    val useYn: Boolean = true
)
