package com.idrsys.ailis.base.application.dto.response

data class AdminInfoResponse(
    val adminId: String,
    val email: String?,
    val adminName: String,
    val deptCd: String?,
    val deptNm: String?
)
