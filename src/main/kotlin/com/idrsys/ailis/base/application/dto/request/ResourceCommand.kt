package com.idrsys.ailis.base.application.dto.request

import com.idrsys.ailis.base.domain.model.Resource
import java.time.ZonedDateTime

data class ResourceCreateCommand(
    val resourceNm: String,
    val resourceTypeCd: String,
    val path: String,
    val depth: Int,
    val selector: String?,
    val method: String?,
    val authCd: String,
) {
    fun toDomain(creater: String, crDtime: ZonedDateTime): Resource =
        Resource(
            resourceNm = resourceNm,
            resourceTypeCd = resourceTypeCd,
            path = path,
            depth = depth,
            selector = selector,
            method = method,
            authCd = authCd,
            useYn = "Y",
            delYn = "N",
            creater = creater,
            createDtime = crDtime,
            updater = creater,
            updateDtime = crDtime
        )
}
