package com.idrsys.ailis.base.domain.model

import org.springframework.data.annotation.Id
import org.springframework.data.annotation.Transient
import org.springframework.data.domain.Persistable
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table
import java.time.LocalDateTime

@Table("base_scm.csy_login_log")
class LoginLog(
    @Id
    @Column("login_log_id")
    var loginLogId: Long? = null,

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

    @Column("creator")
    val creator: String,

    @Column("create_dtime")
    val createDtime: LocalDateTime,

    @Column("updater")
    val updater: String,

    @Column("update_dtime")
    val updateDtime: LocalDateTime

) : Persistable<Long> {

    @Transient
    private var _isNew: Boolean = false

    fun setAsNew() {
        this._isNew = true
    }

    override fun getId(): Long? = loginLogId

    override fun isNew(): Boolean = _isNew
}
