package com.idrsys.ailis.base.application.dto.request.userlog

import java.time.LocalDateTime

data class LoginLogRegisterCommand(
    val userId: String,
    val deptNm: String?,
    val userNm: String?,
    val accessIpAddr: String?,
    val macAddr: String?,
    val loginDtime: LocalDateTime,
    val logoutDtime: LocalDateTime?
)
