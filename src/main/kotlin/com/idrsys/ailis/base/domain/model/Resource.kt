package com.idrsys.ailis.base.domain.model

import com.idrsys.ailis.base.domain.vo.AuditVo
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Embedded
import org.springframework.data.relational.core.mapping.Table

@Table("base_scm.csy_resource")
class Resource(
    resourceId: Long? = null,
    resourceNm: String,
    resourceTypeCd: String,
    path: String,
    depth: Int,
    selector: String?,
    method: String?,
    authCd: String,
    useYn: Char,
    delYn: Char,
    auditInfo: AuditVo
) {
    @Id
    @Column("resource_id")
    val resourceId: Long? = resourceId

    @Column("resource_nm")
    var resourceNm: String = resourceNm
        private set

    @Column("resource_type_cd")
    var resourceTypeCd: String = resourceTypeCd
        private set

    @Column("path")
    var path: String = path
        private set

    @Column("depth")
    var depth: Int = depth
        private set

    @Column("selector")
    var selector: String? = selector
        private set

    @Column("method")
    var method: String? = method
        private set

    @Column("auth_cd")
    var authCd: String = authCd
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
