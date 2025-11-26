package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.response.ApprovalLineResponse
import com.idrsys.ailis.base.application.usecase.ApprovalLineUseCase
import com.idrsys.ailis.base.application.dto.request.approvalLine.ApprovalLineSearchParam
import io.swagger.v3.oas.annotations.Operation
import kotlinx.coroutines.flow.Flow
import org.springdoc.core.annotations.ParameterObject
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/inner/apprLine")
class ApprovalLineInnerController (
  private val approvalLineUseCase: ApprovalLineUseCase
) {
  @GetMapping
  @Operation(summary = "getApprLine", description = "결제라인 리스트 조회")
  suspend fun searchDepartmentsAsList(
    @ParameterObject param: ApprovalLineSearchParam
  ): Flow<ApprovalLineResponse> {
    return approvalLineUseCase.findApprovalLines(param)
  }

}