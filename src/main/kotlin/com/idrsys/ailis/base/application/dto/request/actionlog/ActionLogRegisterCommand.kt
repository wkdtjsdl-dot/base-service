package com.idrsys.ailis.base.application.dto.request.actionlog

data class ActionLogRegisterCommand(
    val menuId: Long? = null,
    val programId: Long? = null,
    val programPath: String? = null,
    val apiUrl: String,
    val apiMethod: String,
    val reqParam: String? = null,
    val accessIpAddr: String? = null,
    val accessMacAddr: String? = null,
    val evntCont: String? = null,
    val downFileNm: String? = null
)
