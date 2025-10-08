package com.idrsys.ailis.base.application.dto.request.user

import com.idrsys.ailis.base.domain.enums.UserStatEnum
import java.time.LocalDate
import java.time.LocalDateTime

data class AdminLoginLogCommand(
    val adminId: String,
    val accessIp: String,
    val loginDtm: LocalDateTime
)

data class UserRegisterCommand(
    val userId: String,
    val userNm: String,
    val deptCd: String?,
    val empNo: String?,
    val langTypeCd: String?,
    val natnCd: String?,
    val userEngNm: String?,
    val ofpoCd: String?,
    val jbpoCd: String?,
    val emailAddr: String?,
    val bzMoblPhno: String?,
    val moblPhno: String?,
    val offcTelNo: String?,
    val offcExtnTelNo: String?,
    val emplDivCd: String,
    val userStat: UserStatEnum,
    val pswd: String,
    val ecnyDt: LocalDate,
    val lcnyDt: LocalDate?,
    val basicRoleCd: String,
    val addRoleLst: String?,
    val remark: String?
)
