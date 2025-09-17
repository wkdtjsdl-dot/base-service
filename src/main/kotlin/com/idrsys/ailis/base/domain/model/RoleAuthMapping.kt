package com.idrsys.ailis.base.domain.model

import com.idrsys.ailis.base.domain.vo.AuditVo
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Embedded
import org.springframework.data.relational.core.mapping.Table
import java.time.ZonedDateTime

@Table("base_scm.csy_role_auth_mpg")
data class RoleAuthMapping(
    @Id
    @Column("role_auth_mpg_id")
    val id: Long? = null,

    @Column("role_cd")
    val roleCd: String,

    @Column("role_div_cd")
    val roleDivCd: String?,

    @Column("role_type_cd")
    val roleTypeCd: String,

    @Column("auth_cd_lst")
    val authCdLst: String?,

    @Column("creater")
    val creater: String,

    @Column("create_dtime")
    val createDtime: ZonedDateTime,

    @Column("updater")
    val updater: String,

    @Column("update_dtime")
    val updateDtime: ZonedDateTime
)
