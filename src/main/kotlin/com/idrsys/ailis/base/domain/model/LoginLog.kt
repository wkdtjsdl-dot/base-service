package com.idrsys.ailis.base.domain.model

import com.idrsys.ailis.base.domain.vo.AuditVo
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Embedded
import org.springframework.data.relational.core.mapping.Table
import java.time.LocalDateTime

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
    val loginDtime: LocalDateTime,

    @Column("logout_dtime")
    val logoutDtime: LocalDateTime?,

    @Column("creater")
    val creater: String,

    @Column("create_dtime")
    val createDtime: LocalDateTime,

    @Column("updater")
    val updater: String,

    @Column("update_dtime")
    val updateDtime: LocalDateTime

)
