package com.idrsys.ailis.base.application.dto.request

data class BatchJobInfoCreateCommand(
    val batchJobNm: String,
    val bzDivCd: String?,
    val batchJobDesc: String?,
    val jobId: String?,
    val batchTypeCd: String,
    val runSche: String?,
    val chargeId: String?,
    val dupRunYn: String = "Y"
)