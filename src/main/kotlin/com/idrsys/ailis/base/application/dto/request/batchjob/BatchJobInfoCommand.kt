package com.idrsys.ailis.base.application.dto.request.batchjob

data class BatchJobInfoCreateCommand(
    val batchJobNm: String,
    val bzDivCd: String?,
    val batchJobDesc: String?,
    val jobId: String?,
    val batchTypeCd: String,
    val runSche: String?,
    val picId: String?,
    val dupRunYn: Boolean = true
)
