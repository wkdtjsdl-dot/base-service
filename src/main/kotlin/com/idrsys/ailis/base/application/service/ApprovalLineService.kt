package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.approvalLine.ApprovalLineSearchParam
import com.idrsys.ailis.base.application.dto.response.ApprovalLineResponse
import com.idrsys.ailis.base.application.required.repository.ApprovalLineCustomRepository
import com.idrsys.ailis.base.application.required.repository.ApprovalLineUserCustomRepository
import com.idrsys.ailis.base.application.required.repository.UserCustomRepository
import com.idrsys.ailis.base.application.usecase.ApprovalLineUseCase
import com.idrsys.ailis.base.domain.model.ApprovalLine
import com.idrsys.ailis.base.domain.model.ApprovalLineSearch
import kotlinx.coroutines.flow.*
import org.springframework.stereotype.Service

@Service
class ApprovalLineService (
  private val approvalLineRepository: ApprovalLineCustomRepository,
  private val userRepository: UserCustomRepository,
  private val approvalLineUserRepository: ApprovalLineUserCustomRepository
) : ApprovalLineUseCase {

  override suspend fun findApprovalLines(param: ApprovalLineSearchParam): Flow<ApprovalLineResponse> {
    val requester = param.userId?.let { userRepository.findById(it) }
      ?: throw IllegalArgumentException("사용자 없음")

    val baseApprovalLines: List<ApprovalLine> =
      if (param.apprDocDtlNo == "1") {
        approvalLineRepository.findBy(param, requester).toList()
      } else {
        emptyList()
      }

    val result = mutableListOf<ApprovalLineResponse>()
    result.addAll(
      baseApprovalLines.map {
        ApprovalLineResponse(
          apprSeq = it.apprSeq,
          apprPersonEmpNo = it.apprPersonEmpNo,
        )
      }
    )

    // 상세번호 0 → 사원이면 팀장 seq3 추가, 상세번호 1 → 사원일 때 팀장 seq3 추가
    if ((param.apprDocDtlNo == "0" || param.apprDocDtlNo == "1") && requester.jbpoCd == "JP_TM") {
      val teamLeader = requester.deptCd?.let { approvalLineUserRepository.findByJbpoCdAndDeptCd("JP_TL", it) }
      if (teamLeader != null) {
        result.add(
          ApprovalLineResponse(
            apprSeq = 3,
            apprPersonEmpNo = teamLeader,
          )
        )
      }
    }

    return result.sortedBy { it.apprSeq }.asFlow()
  }
}