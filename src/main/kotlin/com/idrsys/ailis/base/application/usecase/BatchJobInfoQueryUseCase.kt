package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.response.BatchJobInfoResponse
import kotlinx.coroutines.flow.Flow

interface BatchJobInfoQueryUseCase {
    suspend fun getBatchJobInfo(batchJobId: Long): BatchJobInfoResponse?
    fun getBatchJobInfosByType(batchTypeCd: String): Flow<BatchJobInfoResponse>
    fun getActiveBatchJobInfos(): Flow<BatchJobInfoResponse>
}
