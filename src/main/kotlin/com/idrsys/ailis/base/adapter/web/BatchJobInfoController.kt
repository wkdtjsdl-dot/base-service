package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.BatchJobInfoCreateCommand
import com.idrsys.ailis.base.application.dto.request.BatchJobInfoSearchParam
import com.idrsys.ailis.base.application.dto.response.BatchJobInfoResponse
import com.idrsys.ailis.base.application.usecase.BatchJobInfoCreateUseCase
import com.idrsys.ailis.base.application.usecase.BatchJobInfoQueryUseCase
import com.idrsys.ailis.base.shared.mapper.BatchJobInfoMapper
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import com.idrsys.web.annotation.JwtAuthorization
import com.idrsys.web.annotation.SearchDtoParam
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.enums.ParameterIn
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.tags.Tag
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.web.PageableDefault
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/batch-job-info")
@Tag(name = "BatchJobInfoController", description = "배치작업정보 Controller")
class BatchJobInfoController(
    private val batchJobInfoCreateUseCase: BatchJobInfoCreateUseCase,
    private val batchJobInfoQueryUseCase: BatchJobInfoQueryUseCase,
    private val batchJobInfoMapper: BatchJobInfoMapper
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "createBatchJobInfo", description = "배치작업정보 생성")
    suspend fun createBatchJobInfo(
        @RequestBody command: BatchJobInfoCreateCommand,
        @JwtAuthorization authUser: AuthenticationAdmin
    ): BatchJobInfoResponse {
        val batchJobInfo = batchJobInfoCreateUseCase.createBatchJobInfo(command, authUser)
        return batchJobInfoMapper.toResponse(batchJobInfo)
    }

    @GetMapping
    @Operation(summary = "searchBatchJobInfosPaged", description = "배치작업정보 페이징 목록 조회")
    @Parameter(name = "q", description = "배치작업정보 목록 조회 조건", `in` = ParameterIn.QUERY, schema = Schema(type = "string"))
    @Parameter(name = "page", description = "페이지번호(0부터 시작)", `in` = ParameterIn.QUERY, schema = Schema(type = "integer"))
    @Parameter(name = "size", description = "페이징 사이즈", `in` = ParameterIn.QUERY, schema = Schema(type = "integer"))
    @Parameter(name = "sort", description = "정렬 (예: id,asc)", `in` = ParameterIn.QUERY, schema = Schema(type = "string"))
    suspend fun searchBatchJobInfosPaged(
        @SearchDtoParam @Parameter(hidden = true) param: BatchJobInfoSearchParam,
        @PageableDefault(page = 0, size = 20) pageable: Pageable
    ): Page<BatchJobInfoResponse> {
        return batchJobInfoQueryUseCase.searchBatchJobInfosPaged(param, pageable)
    }

    @GetMapping("/{id}")
    @Operation(summary = "getBatchJobInfo", description = "배치작업정보 단건 조회")
    suspend fun getBatchJobInfo(@PathVariable id: Long): BatchJobInfoResponse? {
        return batchJobInfoQueryUseCase.getBatchJobInfo(id)
    }
}
