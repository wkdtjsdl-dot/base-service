package com.idrsys.ailis.base.application.dto.response

data class UserDetailsResponse(
    val adminId: String,
    val email: String?,
    val passwd: String,
    val accountStateCd: String,
    val roleCodes: List<String> = emptyList(),
    val authorities: List<String>,
    val enabled: Boolean
)
