package com.idrsys.ailis.base.domain.vo

import java.time.ZonedDateTime

data class AuditVo(
    val creater: String,
    val createDtime: ZonedDateTime,
    val updater: String,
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
