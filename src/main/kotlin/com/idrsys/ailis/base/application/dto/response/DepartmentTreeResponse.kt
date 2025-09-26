package com.idrsys.ailis.base.application.dto.response

import com.fasterxml.jackson.annotation.JsonInclude
import com.idrsys.common.kor2dbc.vo.YNEnum

@JsonInclude(JsonInclude.Include.NON_EMPTY)
data class DepartmentTreeResponse(
    val deptCd: String,
    val deptNm: String,
    val useYn: YNEnum,
    val sortOrder: Int,
    val deptLvl: Int,
    var children: List<DepartmentTreeResponse> = mutableListOf()
)