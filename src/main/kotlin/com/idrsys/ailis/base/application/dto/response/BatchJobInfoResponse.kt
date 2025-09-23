package com.idrsys.ailis.base.application.dto.response

import com.idrsys.ailis.base.domain.enums.YNEnum
import java.time.LocalDateTime

data class BatchJobInfoResponse(
    val batchJobId: Long?,
    val batchJobNm: String,
    val bzDivCd: String?,
    val batchJobDesc: String?,
    val jobId: String?,
    val batchTypeCd: String,
    val runSche: String?,
    val chargeId: String?,
    val dupRunYn: String,
    val useYn: YNEnum,
    val creator: String,
    val createDtime: LocalDateTime,
    val updater: String,
    val updateDtime: LocalDateTime
)