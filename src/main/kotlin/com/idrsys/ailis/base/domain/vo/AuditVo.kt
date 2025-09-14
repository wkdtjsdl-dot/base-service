package com.idrsys.ailis.base.domain.vo

import org.springframework.data.relational.core.mapping.Column
import java.time.LocalDateTime

data class AuditVo(
    @Column("creater")
    val creater: String,
    
    @Column("create_dtime")
    val createDtime: LocalDateTime,
    
    @Column("updater")
    val updater: String,
    
    @Column("update_dtime")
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