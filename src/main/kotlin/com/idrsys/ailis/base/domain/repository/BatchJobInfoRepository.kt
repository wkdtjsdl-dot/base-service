package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.domain.model.BatchJobInfo
import kotlinx.coroutines.flow.Flow

interface BatchJobInfoRepository {
    suspend fun save(batchJobInfo: BatchJobInfo): BatchJobInfo
    suspend fun findById(batchJobId: Long): BatchJobInfo?
    fun findByUseYn(useYn: String): Flow<BatchJobInfo>
    fun findByBatchTypeCd(batchTypeCd: String): Flow<BatchJobInfo>
    suspend fun existsById(batchJobId: Long): Boolean
}
