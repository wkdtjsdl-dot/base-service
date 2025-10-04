package com.idrsys.ailis.base.application.dto.response

import com.fasterxml.jackson.annotation.JsonInclude
import com.idrsys.common.kor2dbc.vo.YNEnum
import java.time.LocalDate

data class DepartmentResponse(
    val deptCd: String,
    val deptNm: String,
    val upDeptCd: String?,
    val deptLvl: Int,
    val sortOrder: Int
)

data class DepartmentListResponse(
    val deptCd: String,
    val deptNm: String,
    val deptHeadNm: String?, // 부서장 이름 (추후 구현)
    val useYn: YNEnum
)

data class DepartmentDetailResponse(
    val deptCd: String,
    val upDeptCd: String?,
    val deptNm: String,
    val deptAbbrNm: String?,
    val deptEngNm: String?,
    val deptEngAbbrNm: String?,
    val deptLvl: Int,
    val sortOrder: Int,
    val deptheadId: String?,
    val deptTypeCd: String,
    val locDivCd: String?,
    val deptOpenDt: LocalDate?,
    val deptCloseDt: LocalDate?,
    val telNo: String?,
    val faxNo: String?,
    val zipcd: String?,
    val addr1: String?,
    val addr2: String?,
    val useYn: YNEnum
)

@JsonInclude(JsonInclude.Include.NON_EMPTY)
data class DepartmentTreeResponse(
    val deptCd: String,
    val deptNm: String,
    val useYn: YNEnum,
    val sortOrder: Int,
    val deptLvl: Int,
    var children: List<DepartmentTreeResponse> = mutableListOf()
)
