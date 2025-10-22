package com.idrsys.ailis.base.application.dto.response

import com.fasterxml.jackson.databind.JsonNode
import java.time.LocalDateTime

data class BzStndCodeResponse(
    val cateCd: String,
    val cateNm: String,
    val bzDivCd: String,
    val cateDesc: String?,
    val confVal: JsonNode?,
    val useYn: Boolean,
    val creator: String,
    val createDtime: LocalDateTime,
    val updater: String,
    val updateDtime: LocalDateTime
)