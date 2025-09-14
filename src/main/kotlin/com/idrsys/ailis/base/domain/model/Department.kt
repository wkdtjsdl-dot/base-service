package com.idrsys.ailis.base.domain.model

import com.idrsys.ailis.base.domain.vo.AuditVo
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Embedded
import org.springframework.data.relational.core.mapping.Table
import java.time.LocalDate

@Table("base_scm.cco_dept")
class Department(
    deptCd: String,
    upDeptCd: String,
    deptNm: String,
    deptAbbrNm: String?,
    deptEngNm: String?,
    deptEngAbbrNm: String?,
    deptLvl: Int,
    sortOrder: Int,
    deptheadId: String?,
    deptTypeCd: String,
    locDivCd: String?,
    deptOpenDt: LocalDate,
    deptCloseDt: LocalDate?,
    telNo: String?,
    faxNo: String?,
    zipcd: String?,
    addr1: String?,
    addr2: String?,
    useYn: Char,
    delYn: Char,
    auditInfo: AuditVo
) {
    @Id
    @Column("dept_cd")
    val deptCd: String = deptCd
    
    @Column("up_dept_cd")
    var upDeptCd: String = upDeptCd
        private set
    
    @Column("dept_nm")
    var deptNm: String = deptNm
        private set
    
    @Column("dept_abbr_nm")
    var deptAbbrNm: String? = deptAbbrNm
        private set
    
    @Column("dept_eng_nm")
    var deptEngNm: String? = deptEngNm
        private set
    
    @Column("dept_eng_abbr_nm")
    var deptEngAbbrNm: String? = deptEngAbbrNm
        private set
    
    @Column("dept_lvl")
    var deptLvl: Int = deptLvl
        private set
    
    @Column("sort_order")
    var sortOrder: Int = sortOrder
        private set
    
    @Column("depthead_id")
    var deptheadId: String? = deptheadId
        private set
    
    @Column("dept_type_cd")
    var deptTypeCd: String = deptTypeCd
        private set
    
    @Column("loc_div_cd")
    var locDivCd: String? = locDivCd
        private set
    
    @Column("dept_open_dt")
    var deptOpenDt: LocalDate = deptOpenDt
        private set
    
    @Column("dept_close_dt")
    var deptCloseDt: LocalDate? = deptCloseDt
        private set
    
    @Column("tel_no")
    var telNo: String? = telNo
        private set
    
    @Column("fax_no")
    var faxNo: String? = faxNo
        private set
    
    @Column("zipcd")
    var zipcd: String? = zipcd
        private set
    
    @Column("addr1")
    var addr1: String? = addr1
        private set
    
    @Column("addr2")
    var addr2: String? = addr2
        private set
    
    @Column("use_yn")
    var useYn: Char = useYn
        private set
    
    @Column("del_yn")
    var delYn: Char = delYn
        private set
    
    @Embedded.Nullable
    var auditInfo: AuditVo = auditInfo
        private set
    
    fun updateAudit(updater: String) {
        auditInfo = auditInfo.updateAudit(updater)
    }
}