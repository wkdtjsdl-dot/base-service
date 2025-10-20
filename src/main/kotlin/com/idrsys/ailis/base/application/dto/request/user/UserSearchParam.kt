package com.idrsys.ailis.base.application.dto.request.user

data class UserSearchParam(
    val userNm: String? = null,
    val emailAddr: String? = null,
    val deptCds: List<String>? = null,
    val useYN: Boolean? = null
)
