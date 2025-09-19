package com.idrsys.ailis.base.application.dto

import com.idrsys.web.resolver.dto.JwtAuthenticationUser
import io.jsonwebtoken.Claims

data class AuthenticationAdmin(
    val adminId: String = "",
    val email: String? = null,
    val accountStateCd: String = "",
    val roleCodes: List<String> = emptyList(),
    val authorities: List<String> = emptyList(),
) : JwtAuthenticationUser {
    override fun jwtAuthenticationUserByJwtClaims(claims: Claims): JwtAuthenticationUser =
        this.copy(
            adminId = claims["adminId"].toString(),
            email = claims["email"].toString(),
            accountStateCd = claims["accountStateCd"]?.toString() ?: "",
            roleCodes = claims["roleCodes"]?.toString()?.split(",") ?: emptyList(),
            authorities = claims["authorities"]?.toString()?.split(",") ?: emptyList()
        )
}
