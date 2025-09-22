package com.idrsys.ailis.base.domain.vo

import java.time.LocalDateTime

data class AuditVo(
    val creater: String,
    val createDtime: LocalDateTime,
    val updater: String,
    val updateDtime: LocalDateTime
) {

    companion object {
        fun create(worker: String): AuditVo {
            val now = LocalDateTime.now()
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
            updateDtime = LocalDateTime.now()
        )
    }
}
