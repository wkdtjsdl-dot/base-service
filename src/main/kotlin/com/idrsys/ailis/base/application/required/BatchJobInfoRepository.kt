package com.idrsys.ailis.base.application.required

import com.idrsys.ailis.base.application.dto.request.BatchJobInfoSearchParam
import com.idrsys.ailis.base.domain.model.BatchJobInfo
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable

interface BatchJobInfoRepository {
    suspend fun save(batchJobInfo: BatchJobInfo): BatchJobInfo
    suspend fun findById(batchJobId: Long): BatchJobInfo?
    suspend fun searchBatchJobInfosPaged(searchParam: BatchJobInfoSearchParam, pageable: Pageable): Page<BatchJobInfo>
    suspend fun existsById(batchJobId: Long): Boolean
}
