package com.idrsys.ailis.base.domain.model

import org.springframework.data.annotation.Id
import org.springframework.data.annotation.Transient
import org.springframework.data.domain.Persistable
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table
import java.time.LocalDateTime

@Table("base_scm.csy_action_log")
class ActionLog(
    @Id
    @Column("action_log_id")
    var actionLogId: Long? = null,

    @Column("menu_id")
    val menuId: Long? = null,

    @Column("program_id")
    val programId: Long? = null,

    @Column("program_path")
    val programPath: String? = null,

    @Column("api_url")
    val apiUrl: String,

    @Column("api_method")
    val apiMethod: String,

    @Column("req_param")
    val reqParam: String? = null,

    @Column("access_ip_addr")
    val accessIpAddr: String? = null,

    @Column("access_mac_addr")
    val accessMacAddr: String? = null,

    @Column("evnt_cont")
    val evntCont: String? = null,

    @Column("down_file_nm")
    val downFileNm: String? = null,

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

    override fun getId(): Long? = actionLogId

    override fun isNew(): Boolean = _isNew
}
