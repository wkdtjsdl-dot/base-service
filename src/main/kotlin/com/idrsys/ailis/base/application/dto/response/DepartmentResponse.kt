package com.idrsys.ailis.base.application.dto.response

data class DepartmentResponse(
    val deptCd: String,
    val deptNm: String,
    val upDeptCd: String?,
    val deptLvl: Int,
    val sortOrder: Int
)
