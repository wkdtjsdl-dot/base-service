package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.batchjob.BatchJobInfoCreateCommand
import com.idrsys.ailis.base.application.dto.request.batchjob.BatchJobInfoSearchParam
import com.idrsys.ailis.base.application.dto.response.BatchJobInfoResponse
import com.idrsys.ailis.base.application.usecase.BatchJobInfoCreateUseCase
import com.idrsys.ailis.base.application.usecase.BatchJobInfoQueryUseCase
import com.idrsys.ailis.base.domain.model.BatchJobInfo
import com.idrsys.ailis.base.application.required.repository.BatchJobInfoRepository
import com.idrsys.ailis.base.shared.mapper.BatchJobInfoMapper
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import io.github.oshai.kotlinlogging.KotlinLogging
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional(readOnly = true)
class BatchJobInfoService(
    private val batchJobInfoRepository: BatchJobInfoRepository,
    private val batchJobInfoMapper: BatchJobInfoMapper
) : BatchJobInfoQueryUseCase, BatchJobInfoCreateUseCase {
    private val log = KotlinLogging.logger {}

    override suspend fun getBatchJobInfo(batchJobId: Long): BatchJobInfoResponse? {
        return batchJobInfoRepository.findById(batchJobId)?.let { batchJobInfo ->
            batchJobInfoMapper.toResponse(batchJobInfo)
        }
    }

    override suspend fun searchBatchJobInfosPaged(
        searchParam: BatchJobInfoSearchParam,
        pageable: Pageable
    ): Page<BatchJobInfoResponse> {
        val pagedResult = batchJobInfoRepository.searchBatchJobInfosPaged(searchParam, pageable)
        return pagedResult.map { batchJobInfo ->
            batchJobInfoMapper.toResponse(batchJobInfo)
        }
    }

    override suspend fun searchBatchJobInfos(searchParam: BatchJobInfoSearchParam): Flow<BatchJobInfoResponse> =
        batchJobInfoRepository.searchBatchJobInfos(searchParam)
            .map { batchJobInfo ->
                batchJobInfoMapper.toResponse(batchJobInfo)
            }

    @Transactional(readOnly = false)
    override suspend fun createBatchJobInfo(command: BatchJobInfoCreateCommand, authUser: AuthenticationAdmin): BatchJobInfo {
        val batchJobInfo = batchJobInfoMapper.toDomain(command, authUser.adminId, LocalDateTime.now())
        return batchJobInfoRepository.save(batchJobInfo).also {
            log.debug { "BatchJobInfo created: ${it.batchJobId}, ${it.batchJobNm}" }
        }
    }
}
