package com.idrsys.ailis.base.adapter.persistence.mapper

import com.idrsys.ailis.base.application.dto.response.DepartmentByUser
import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.ailis.base.generated.jooq.Tables.CCO_DEPT_TYPE
import com.idrsys.ailis.base.generated.jooq.Tables.CCO_USER
import com.idrsys.ailis.base.generated.jooq.tables.CcoDept.CCO_DEPT
import io.r2dbc.spi.Row

internal fun Row.toDepartment(): Department {
    return Department(
        deptCd = req(CCO_DEPT.DEPT_CD),
        upDeptCd = opt(CCO_DEPT.UP_DEPT_CD),
        deptNm = req(CCO_DEPT.DEPT_NM),
        deptAbbrNm = opt(CCO_DEPT.DEPT_ABBR_NM),
        deptEngNm = opt(CCO_DEPT.DEPT_ENG_NM),
        deptEngAbbrNm = opt(CCO_DEPT.DEPT_ENG_ABBR_NM),
        deptLvl = req(CCO_DEPT.DEPT_LVL),
        sortOrder = req(CCO_DEPT.SORT_ORDER),
        deptheadId = opt(CCO_DEPT.DEPTHEAD_ID),
        deptTypeCd = req(CCO_DEPT.DEPT_TYPE_CD),
        locDivCd = opt(CCO_DEPT.LOC_DIV_CD),
        deptOpenDt = opt(CCO_DEPT.DEPT_OPEN_DT),
        deptCloseDt = opt(CCO_DEPT.DEPT_CLOSE_DT),
        telNo = opt(CCO_DEPT.TEL_NO),
        faxNo = opt(CCO_DEPT.FAX_NO),
        zipcd = opt(CCO_DEPT.ZIPCD),
        addr1 = opt(CCO_DEPT.ADDR1),
        addr2 = opt(CCO_DEPT.ADDR2),
        bzoffiCd = opt(CCO_DEPT.BZOFFI_CD),
        useYn = req(CCO_DEPT.USE_YN),
        barcodeStartNo = opt(CCO_DEPT.BARCODE_START_NO),
        barcodeEndNo = opt(CCO_DEPT.BARCODE_END_NO),
        creator = req(CCO_DEPT.CREATOR),
        createDtime = req(CCO_DEPT.CREATE_DTIME),
        updater = req(CCO_DEPT.UPDATER),
        updateDtime = req(CCO_DEPT.UPDATE_DTIME),
        branchBcd = opt(CCO_DEPT.BRANCH_BCD),
    )
}

/**
 dept 데이터 정합성 문제로 user에서 사용하는 dept에는 아래 값이 null 일 경우 return
 */
internal fun Row.toDepartmentOrNull(): Department? {
    val deptCd = opt(CCO_DEPT.DEPT_CD)
    val deptNm = opt(CCO_DEPT.DEPT_NM)

    if (deptCd == null || deptNm == null) {
        return null
    }

    return Department(
        deptCd = deptCd,
        upDeptCd = opt(CCO_DEPT.UP_DEPT_CD),
        deptNm = deptNm,
        deptAbbrNm = opt(CCO_DEPT.DEPT_ABBR_NM),
        deptEngNm = opt(CCO_DEPT.DEPT_ENG_NM),
        deptEngAbbrNm = opt(CCO_DEPT.DEPT_ENG_ABBR_NM),
        deptLvl = req(CCO_DEPT.DEPT_LVL),
        sortOrder = req(CCO_DEPT.SORT_ORDER),
        deptheadId = opt(CCO_DEPT.DEPTHEAD_ID),
        deptTypeCd = req(CCO_DEPT.DEPT_TYPE_CD),
        locDivCd = opt(CCO_DEPT.LOC_DIV_CD),
        deptOpenDt = opt(CCO_DEPT.DEPT_OPEN_DT),
        deptCloseDt = opt(CCO_DEPT.DEPT_CLOSE_DT),
        telNo = opt(CCO_DEPT.TEL_NO),
        faxNo = opt(CCO_DEPT.FAX_NO),
        zipcd = opt(CCO_DEPT.ZIPCD),
        addr1 = opt(CCO_DEPT.ADDR1),
        addr2 = opt(CCO_DEPT.ADDR2),
        bzoffiCd = opt(CCO_DEPT.BZOFFI_CD),
        useYn = req(CCO_DEPT.USE_YN),
        barcodeStartNo = opt(CCO_DEPT.BARCODE_START_NO),
        barcodeEndNo = opt(CCO_DEPT.BARCODE_END_NO),
        creator = req(CCO_DEPT.CREATOR),
        createDtime = req(CCO_DEPT.CREATE_DTIME),
        updater = req(CCO_DEPT.UPDATER),
        updateDtime = req(CCO_DEPT.UPDATE_DTIME),
        branchBcd = opt(CCO_DEPT.BRANCH_BCD),
    )
}

internal fun Row.toDepartmentType(): Department {
    return Department(
        deptCd = req(CCO_DEPT.DEPT_CD),
        upDeptCd = opt(CCO_DEPT.UP_DEPT_CD),
        deptNm = req(CCO_DEPT.DEPT_NM),
        deptAbbrNm = opt(CCO_DEPT.DEPT_ABBR_NM),
        deptEngNm = opt(CCO_DEPT.DEPT_ENG_NM),
        deptEngAbbrNm = opt(CCO_DEPT.DEPT_ENG_ABBR_NM),
        deptLvl = req(CCO_DEPT.DEPT_LVL),
        sortOrder = req(CCO_DEPT.SORT_ORDER),
        deptheadId = opt(CCO_DEPT.DEPTHEAD_ID),
        deptTypeCd = req(CCO_DEPT_TYPE.DEPT_TYPE_CD),
        locDivCd = opt(CCO_DEPT.LOC_DIV_CD),
        deptOpenDt = opt(CCO_DEPT.DEPT_OPEN_DT),
        deptCloseDt = opt(CCO_DEPT.DEPT_CLOSE_DT),
        telNo = opt(CCO_DEPT.TEL_NO),
        faxNo = opt(CCO_DEPT.FAX_NO),
        zipcd = opt(CCO_DEPT.ZIPCD),
        addr1 = opt(CCO_DEPT.ADDR1),
        addr2 = opt(CCO_DEPT.ADDR2),
        bzoffiCd = opt(CCO_DEPT.BZOFFI_CD),
        useYn = req(CCO_DEPT.USE_YN),
        barcodeStartNo = opt(CCO_DEPT.BARCODE_START_NO),
        barcodeEndNo = opt(CCO_DEPT.BARCODE_END_NO),
        creator = req(CCO_DEPT.CREATOR),
        createDtime = req(CCO_DEPT.CREATE_DTIME),
        updater = req(CCO_DEPT.UPDATER),
        updateDtime = req(CCO_DEPT.UPDATE_DTIME),
        branchBcd = opt(CCO_DEPT.BRANCH_BCD),
    )
}

internal fun Row.toDepartmentByUser(): DepartmentByUser {
    return DepartmentByUser(
        deptCd = req(CCO_DEPT.DEPT_CD),
        deptNm = req(CCO_DEPT.DEPT_NM),
        userId = req(CCO_USER.USER_ID),
        userNm = req(CCO_USER.USER_NM)
    )
}
