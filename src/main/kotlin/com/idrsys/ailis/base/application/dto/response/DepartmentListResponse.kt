package com.idrsys.ailis.base.application.dto.response

import com.idrsys.common.kor2dbc.vo.YNEnum

data class DepartmentListResponse(
    val deptCd: String,
    val deptNm: String,
    val deptHeadNm: String?, // 부서장 이름 (추후 구현)
    val useYn: YNEnum
)
