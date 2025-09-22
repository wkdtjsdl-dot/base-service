package com.idrsys.ailis.base.application.dto.request

import com.idrsys.data.vo.YNEnum
import java.time.LocalDateTime

data class AdminLoginLogCommand(
//    val adminId: String,
//    val deptNm: String?,
//    val userNm: String?,
//    val accessIpAddr: String?,
//    val macAddr: String?,
//    val loginDtime: LocalDateTime?
    val adminId: String,
    val accessIp: String,
    val loginDtm: LocalDateTime
)
