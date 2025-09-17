package com.idrsys.ailis.base.domain.model

import org.springframework.data.relational.core.mapping.Table
import java.time.LocalDate
import java.time.OffsetDateTime

@Table("base_scm.cco_dept")
data class Department(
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
    val useYn: String,
    val delYn: String,
    val creater: String,
    val createDtime: OffsetDateTime,
    val updater: String,
    val updateDtime: OffsetDateTime
)