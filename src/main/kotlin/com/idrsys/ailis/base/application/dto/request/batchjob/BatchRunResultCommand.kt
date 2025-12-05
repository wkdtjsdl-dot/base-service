package com.idrsys.ailis.base.application.dto.request.batchjob

import java.time.LocalDateTime

data class BatchRunResultInsertCommand(
    val batchJobId: Long,
    val batchStatCd: String,
    val startDtime: LocalDateTime,
    val creator: String
)

data class BatchRunResultUpdateCommand(
    val batchStatCd: String,
    val endDtime: LocalDateTime,
    val procCnt: Int? = null,
    val batchRunRslt: String? = null,
    val updater: String
)
