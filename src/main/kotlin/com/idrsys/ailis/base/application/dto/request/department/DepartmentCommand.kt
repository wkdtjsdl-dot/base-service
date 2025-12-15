package com.idrsys.ailis.base.application.dto.request.department


import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.time.LocalDate

data class DepartmentRegisterCommand(
    @field:NotBlank
    val deptCd: String,
    @field:NotBlank
    val deptNm: String,
    val upDeptCd: String?,
    val deptheadId: String?,
    @field:NotNull
    val deptLvl: Int,
    @field:NotNull
    val sortOrder: Int,
    @field:NotBlank
    val deptTypeCd: String,
    val deptAbbrNm: String?,
    val deptEngNm: String?,
    val deptEngAbbrNm: String?,
    val deptOpenDt: LocalDate?,
    val deptCloseDt: LocalDate?,
    @field:NotNull
    val useYn: Boolean,
    val telNo: String?,
    val faxNo: String?,
    val zipcd: String?,
    val addr1: String?,
    val addr2: String?,
    val bzoffiCd: String?,
    val barcodeStartNo: String?,
    val barcodeEndNo: String?
)

data class DepartmentUpdateCommand(
    val upDeptCd: String?,
    @field:NotBlank
    val deptNm: String,
    val deptAbbrNm: String?,
    val deptEngNm: String?,
    val deptEngAbbrNm: String?,
    @field:NotNull
    val deptLvl: Int,
    @field:NotNull
    val sortOrder: Int,
    val deptheadId: String?,
    @field:NotBlank
    val deptTypeCd: String,
    val locDivCd: String?,
    val deptOpenDt: LocalDate?,
    val deptCloseDt: LocalDate?,
    val telNo: String?,
    val faxNo: String?,
    val zipcd: String?,
    val addr1: String?,
    val addr2: String?,
    val bzoffiCd: String?,
    @field:NotNull
    val useYn: Boolean,
    val barcodeStartNo: String?,
    val barcodeEndNo: String?
)
