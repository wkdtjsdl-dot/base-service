package com.idrsys.ailis.base.application.dto.request.bzstnd

data class BzStndCodeRegisterCommand(
    val cateCd: String,
    val cateNm: String,
    val bzDivCd: String,
    val cateDesc: String? = null,
//    val confVal: Map<String, Any?>? = null,
    val useYn: Boolean
)

data class BzStndCodeUpdateCommand(
    val cateNm: String,
    val bzDivCd: String,
    val cateDesc: String?,
//    val confVal: Map<String, Any?>?
)