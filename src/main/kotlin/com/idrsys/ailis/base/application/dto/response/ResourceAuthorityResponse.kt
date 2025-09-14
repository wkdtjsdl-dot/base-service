package com.idrsys.ailis.base.application.dto.response

import org.springframework.http.HttpMethod

data class ResourceAuthorityResponse(
    val resourceUrl: String,
    val method: HttpMethod?,
    val depth: Int,
    val authorities: Set<String>
)