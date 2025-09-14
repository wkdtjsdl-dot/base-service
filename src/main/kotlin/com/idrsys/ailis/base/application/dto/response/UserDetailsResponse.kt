package com.idrsys.ailis.base.application.dto.response

data class UserDetailsResponse(
    val username: String,
    val password: String,
    val authorities: List<String>,
    val enabled: Boolean,
    val accountNonExpired: Boolean = true,
    val accountNonLocked: Boolean = true,
    val credentialsNonExpired: Boolean = true
)