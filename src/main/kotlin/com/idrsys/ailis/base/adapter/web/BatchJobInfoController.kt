package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.batchjob.BatchJobInfoCreateCommand
import com.idrsys.ailis.base.application.dto.request.batchjob.BatchJobInfoSearchParam
import com.idrsys.ailis.base.application.dto.request.batchjob.BatchJobInfoUpdateCommand
import com.idrsys.ailis.base.application.dto.request.batchjob.BatchRunResultSearchParam
import com.idrsys.ailis.base.application.dto.response.BatchJobInfoResponse
import com.idrsys.ailis.base.application.dto.response.BatchRunResultResponse
import com.idrsys.ailis.base.application.usecase.BatchJobInfoUseCase
import com.idrsys.ailis.base.shared.mapper.BatchJobInfoMapper
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import com.idrsys.web.annotation.JwtAuthorization
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag
import org.springdoc.core.annotations.ParameterObject
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.web.PageableDefault
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/batch-jobs")
@Tag(name = "BatchJobInfoController", description = "배치작업정보 Controller")
class BatchJobInfoController(
    private val batchJobInfoUseCase: BatchJobInfoUseCase,
    private val batchJobInfoMapper: BatchJobInfoMapper
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "createBatchJobInfo", description = "배치작업정보 생성")
    suspend fun createBatchJobInfo(
        @RequestBody command: BatchJobInfoCreateCommand,
        @JwtAuthorization auth: AuthenticationAdmin
    ): BatchJobInfoResponse {
        val batchJobInfo = batchJobInfoUseCase.createBatchJobInfo(command, auth.adminId)
        return batchJobInfoMapper.toResponse(batchJobInfo)
    }

    @GetMapping("/result")
    @Operation(summary = "searchBatchRunResultsPaged", description = "배치작업 실행결과 목록 조회")
    suspend fun searchBatchRunResultsPaged(
        @ParameterObject param: BatchRunResultSearchParam,
        @PageableDefault(page = 0, size = 15) pageable: Pageable
    ): Page<BatchRunResultResponse> {
        return batchJobInfoUseCase.searchBatchJobResultsPaged(param, pageable)
    }

    @GetMapping
    @Operation(summary = "searchBatchJobInfosPaged", description = "배치작업정보 페이징 목록 조회")
    suspend fun searchBatchJobInfosPaged(
        @ParameterObject param: BatchJobInfoSearchParam,
        @PageableDefault(page = 0, size = 20) pageable: Pageable
    ): Page<BatchJobInfoResponse> {
        return batchJobInfoUseCase.searchBatchJobInfosPaged(param, pageable)
    }

    @GetMapping("/{jobId}")
    @Operation(summary = "getBatchJobInfo", description = "배치작업정보 단건 조회")
    suspend fun getBatchJobInfo(@PathVariable jobId: Long): BatchJobInfoResponse? {
        return batchJobInfoUseCase.getBatchJobInfo(jobId)
    }

    @PutMapping("/{jobId}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "updateBatchJobInfo", description = "배치작업정보 수정")
    suspend fun updateBatchJobInfo(
        @PathVariable jobId: Long,
        @RequestBody command: BatchJobInfoUpdateCommand,
        @JwtAuthorization @Parameter(hidden = true) auth: AuthenticationAdmin
    ): BatchJobInfoResponse {
        val batchJobInfo = batchJobInfoUseCase.updateBatchJobInfo(jobId, command, auth.adminId)
        return batchJobInfoMapper.toResponse(batchJobInfo)
    }
}
