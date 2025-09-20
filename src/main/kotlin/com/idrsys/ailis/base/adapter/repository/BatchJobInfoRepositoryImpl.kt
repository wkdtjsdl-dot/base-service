package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.domain.model.BatchJobInfo
import com.idrsys.ailis.base.domain.repository.BatchJobInfoRepository
import kotlinx.coroutines.flow.Flow
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.stereotype.Repository

@Repository
interface BatchJobInfoDataRepository : CoroutineCrudRepository<BatchJobInfo, Long> {
    fun findByUseYn(useYn: String): Flow<BatchJobInfo>
    fun findByBatchTypeCd(batchTypeCd: String): Flow<BatchJobInfo>
}

@Repository
class BatchJobInfoRepositoryImpl(
    private val batchJobInfoDataRepository: BatchJobInfoDataRepository,
) : BatchJobInfoRepository {

    override suspend fun save(batchJobInfo: BatchJobInfo): BatchJobInfo = batchJobInfoDataRepository.save(batchJobInfo)

    override suspend fun findById(batchJobId: Long): BatchJobInfo? = batchJobInfoDataRepository.findById(batchJobId)

    override fun findByUseYn(useYn: String): Flow<BatchJobInfo> = batchJobInfoDataRepository.findByUseYn(useYn)

    override fun findByBatchTypeCd(batchTypeCd: String): Flow<BatchJobInfo> = batchJobInfoDataRepository.findByBatchTypeCd(batchTypeCd)

    override suspend fun existsById(batchJobId: Long): Boolean = batchJobInfoDataRepository.existsById(batchJobId)

}
