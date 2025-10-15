package com.idrsys.ailis.base.application.dto.response

import java.time.LocalDateTime

data class BatchJobInfoResponse(
    val batchJobId: Long?,
    val batchJobNm: String,
    val bzDivCd: String?,
    val batchJobDesc: String?,
    val jobId: String?,
    val batchTypeCd: String,
    val runSche: String?,
    val picId: String?,
    val dupRunYn: Boolean,
    val useYn: Boolean,
    val creator: String,
    val createDtime: LocalDateTime,
    val updater: String,
    val updateDtime: LocalDateTime
)
