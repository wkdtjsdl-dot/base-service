package com.idrsys.ailis.base.application.dto.response

import com.fasterxml.jackson.annotation.JsonProperty
import com.idrsys.ailis.base.domain.enums.ResourceMethodEnum

data class ResourceAuthorityResponse(
    val resourceUrl: String,
    val method: ResourceMethodEnum?,
    val depth: Int,
    val authorities: Set<String>
)
