package com.idrsys.ailis.base.application.dto.request.department

import com.idrsys.common.kor2dbc.vo.YNEnum

data class DepartmentSearchParam(
    val deptNm: String? = null,
    val useYn: YNEnum? = null
)
