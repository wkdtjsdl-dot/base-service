package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.BatchJobInfoCreateCommand
import com.idrsys.ailis.base.application.dto.response.BatchJobInfoResponse
import com.idrsys.ailis.base.application.usecase.BatchJobInfoCreateUseCase
import com.idrsys.ailis.base.application.usecase.BatchJobInfoQueryUseCase
import com.idrsys.ailis.base.shared.mapper.BatchJobInfoMapper
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import com.idrsys.web.annotation.JwtAuthorization
import kotlinx.coroutines.flow.Flow
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/batch-job-info")
class BatchJobInfoController(
    private val batchJobInfoCreateUseCase: BatchJobInfoCreateUseCase,
    private val batchJobInfoQueryUseCase: BatchJobInfoQueryUseCase,
    private val batchJobInfoMapper: BatchJobInfoMapper
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    suspend fun createBatchJobInfo(
        @RequestBody command: BatchJobInfoCreateCommand,
        @JwtAuthorization authUser: AuthenticationAdmin
    ): BatchJobInfoResponse {
        val batchJobInfo = batchJobInfoCreateUseCase.createBatchJobInfo(command, authUser)
        return batchJobInfoMapper.toResponse(batchJobInfo)
    }

    @GetMapping("/{id}")
    suspend fun getBatchJobInfo(@PathVariable id: Long): BatchJobInfoResponse? {
        return batchJobInfoQueryUseCase.getBatchJobInfo(id)
    }

    @GetMapping("/type/{batchTypeCd}")
    fun getBatchJobInfosByType(@PathVariable batchTypeCd: String): Flow<BatchJobInfoResponse> {
        return batchJobInfoQueryUseCase.getBatchJobInfosByType(batchTypeCd)
    }

    @GetMapping("/active")
    fun getActiveBatchJobInfos(): Flow<BatchJobInfoResponse> {
        return batchJobInfoQueryUseCase.getActiveBatchJobInfos()
    }
}
