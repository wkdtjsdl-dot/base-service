package com.idrsys.ailis.base.domain.vo

import org.springframework.data.relational.core.mapping.Column
import java.time.ZonedDateTime

data class AuditVo(
    @Column("creater")
    val creater: String,

    @Column("create_dtime")
    val createDtime: ZonedDateTime,

    @Column("updater")
    val updater: String,

    @Column("update_dtime")
    val updateDtime: ZonedDateTime
) {

    companion object {
        fun create(worker: String): AuditVo {
            val now = ZonedDateTime.now()
            return AuditVo(
                creater = worker,
                createDtime = now,
                updater = worker,
                updateDtime = now
            )
        }
    }

    fun updateAudit(updater: String): AuditVo {
        require(updater.isNotBlank()) { "수정자가 지정되지 않았습니다." }

        return copy(
            updater = updater,
            updateDtime = ZonedDateTime.now()
        )
    }
}
