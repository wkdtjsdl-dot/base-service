package com.idrsys.ailis.base.application.dto.request.userlog

import java.time.LocalDateTime

data class LoginLogCommand(
    val pageUrl: String,
    val requestUrl: String,
    val apiMethod: String,
    val reqParam: String?,
    val accessIpAddr: String?,
    val timestamp: LocalDateTime,
    val reqUser: String
)