package com.idrsys.ailis.base.application.dto.request

import java.time.LocalDate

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
    val userStat: String,
    val pswd: String,
    val ecnyDt: LocalDate,
    val lcnyDt: LocalDate?,
    val basicRoleCd: String,
    val addRoleLst: String?,
    val remark: String?
)
