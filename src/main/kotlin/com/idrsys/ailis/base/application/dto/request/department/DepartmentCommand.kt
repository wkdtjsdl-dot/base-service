package com.idrsys.ailis.base.application.dto.request.department

import java.time.LocalDate

data class DepartmentRegisterCommand(
    val deptCd: String,
    val upDeptCd: String?,
    val deptNm: String,
    val deptLvl: Int,
    val sortOrder: Int,
    val deptTypeCd: String,
    val deptOpenDt: LocalDate?
)
