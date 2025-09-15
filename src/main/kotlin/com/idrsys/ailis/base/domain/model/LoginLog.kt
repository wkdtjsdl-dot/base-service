package com.idrsys.ailis.base.domain.model

import com.idrsys.ailis.base.domain.vo.AuditVo
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Embedded
import org.springframework.data.relational.core.mapping.Table
import java.time.LocalDateTime
import java.time.ZonedDateTime

@Table("base_scm.csy_login_log")
data class LoginLog(
    @Id
    @Column("login_log_id")
    val id: Long? = null,

    @Column("user_id")
    val userId: String,

    @Column("dept_nm")
    val deptNm: String?,

    @Column("user_nm")
    val userNm: String?,

    @Column("access_ip_addr")
    val accessIpAddr: String?,

    @Column("mac_addr")
    val macAddr: String?,

    @Column("login_dtime")
    val loginDtime: ZonedDateTime,

    @Column("logout_dtime")
    val logoutDtime: ZonedDateTime?,

    @Column("creater")
    val creater: String,

    @Column("create_dtime")
    val createDtime: ZonedDateTime,

    @Column("updater")
    val updater: String,

    @Column("update_dtime")
    val updateDtime: ZonedDateTime

)
