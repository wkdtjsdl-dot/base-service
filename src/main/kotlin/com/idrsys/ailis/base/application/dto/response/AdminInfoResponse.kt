package com.idrsys.ailis.base.application.dto.response

data class AdminInfoResponse(
    val adminId: String,
    val userNm: String,
    val deptNm: String?,
    val email: String?,
    val phone: String?,
    val useYn: Boolean,
    val authorities: List<String>
)