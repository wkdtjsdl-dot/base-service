package com.idrsys.ailis.base.application.dto.response.actionlog

import java.time.LocalDateTime

data class ActionLogResponse(
    val actionLogId: Long,
    val menuId: Long?,
    val programId: Long?,
    val programPath: String?,
    val apiUrl: String,
    val apiMethod: String,
    val reqParam: String?,
    val accessIpAddr: String?,
    val accessMacAddr: String?,
    val evntCont: String?,
    val downFileNm: String?,
    val creator: String,
    val createDtime: LocalDateTime,
    val updater: String,
    val updateDtime: LocalDateTime,
    // CcoUser 조인 필드
    val deptCd: String?,
    val deptNm: String?,
    val userId: String,
    val userNm: String?,
    val scrnId: String?,
    val scrnNm: String?
)
