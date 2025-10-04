package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.batchjob.BatchJobInfoSearchParam
import com.idrsys.ailis.base.application.dto.response.BatchJobInfoResponse
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable

interface BatchJobInfoQueryUseCase {
    suspend fun getBatchJobInfo(batchJobId: Long): BatchJobInfoResponse?
    suspend fun searchBatchJobInfosPaged(searchParam: BatchJobInfoSearchParam, pageable: Pageable): Page<BatchJobInfoResponse>
}
