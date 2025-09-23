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
import io.swagger.v3.oas.annotations.Parameter
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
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

    @GetMapping
    suspend fun searchBatchJobInfosPaged(
        @SearchDtoParam @Parameter(hidden = true) param: BatchJobInfoSearchParam,
        @RequestParam("page") page: Int,
        @RequestParam("size") size: Int,
    ): Page<BatchJobInfoResponse> {
        val pageable = createPageable(page, size)
        return batchJobInfoQueryUseCase.searchBatchJobInfosPaged(param, pageable)
    }

    @GetMapping("/{id}")
    suspend fun getBatchJobInfo(@PathVariable id: Long): BatchJobInfoResponse? {
        return batchJobInfoQueryUseCase.getBatchJobInfo(id)
    }

    private fun createPageable(page: Int, size: Int, sort: String? = null): Pageable {
        return if (sort != null) {
            val sortParts = sort.split(",")
            val property = sortParts[0]
            val direction = if (sortParts.size > 1 && sortParts[1].lowercase() == "desc") {
                Sort.Direction.DESC
            } else {
                Sort.Direction.ASC
            }
            PageRequest.of(page, size, Sort.by(direction, property))
        } else {
            PageRequest.of(page, size)
        }
    }
}
