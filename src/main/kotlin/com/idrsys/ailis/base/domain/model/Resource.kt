package com.idrsys.ailis.base.domain.model

import com.idrsys.ailis.base.domain.vo.AuditVo
import com.idrsys.ailis.base.infrastructure.config.UuidGeneratedId
import org.springframework.data.annotation.Id
import org.springframework.data.annotation.Transient
import org.springframework.data.domain.Persistable
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Embedded
import org.springframework.data.relational.core.mapping.Table
import java.time.ZonedDateTime
import java.util.*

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
    useYn: String,
    delYn: String,
    creater: String,
    createDtime: ZonedDateTime,
    updater: String,
    updateDtime: ZonedDateTime
) {
    @Id
    @UuidGeneratedId(idFieldName = "id")
    @Column("resource_id")
    val id: Long? = resourceId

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
    var useYn: String = useYn
        private set

    @Column("del_yn")
    var delYn: String = delYn
        private set

    @Column("creater")
    var creater: String = creater
        private set

    @Column("create_dtime")
    var createDtime: ZonedDateTime = createDtime
        private set

    @Column("updater")
    var updater: String = updater
        private set

    @Column("update_dtime")
    var updateDtime: ZonedDateTime = updateDtime
        private set
}
