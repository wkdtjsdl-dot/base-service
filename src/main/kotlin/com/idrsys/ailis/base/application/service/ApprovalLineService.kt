package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.approvalLine.ApprovalLineSearchParam
import com.idrsys.ailis.base.application.dto.response.ApprovalLineResponse
import com.idrsys.ailis.base.application.required.repository.ApprovalLineCustomRepository
import com.idrsys.ailis.base.application.required.repository.DepartmentCustomRepository
import com.idrsys.ailis.base.application.required.repository.UserCustomRepository
import com.idrsys.ailis.base.application.usecase.ApprovalLineUseCase
import com.idrsys.ailis.base.domain.model.ApprovalLine
import kotlinx.coroutines.flow.*
import org.springframework.stereotype.Service

@Service
class ApprovalLineService (
  private val approvalLineRepository: ApprovalLineCustomRepository,
  private val userRepository: UserCustomRepository,
  private val deptRepository: DepartmentCustomRepository,
) : ApprovalLineUseCase {

  override suspend fun findApprovalLines(param: ApprovalLineSearchParam): Flow<ApprovalLineResponse> {
    val requester = param.userId?.let { userRepository.findById(it) }
      ?: throw IllegalArgumentException("사용자 없음")
    
    val dept = requester.deptCd?.let { deptRepository.findById(it)}
      ?: throw IllegalArgumentException("부서 없음")

    // 문서 상세가 1인 경우 결제라인 테이블 조회, 0인 경우 빈 배열 리턴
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

    // deptHeadId 앞 00 제거
    val deptHeadId = dept.deptheadId
      ?.let { if (it.length == 8 && it.startsWith("00")) it.substring(2) else it }

    // 문서 상세 번호가 0인 경우(상신자 상관X), deptheadId를 0으로 추가
    // 유저가 부서장이 아닌 경우, deptheadId를 0으로 추가
    if(param.apprDocDtlNo == "0" || requester.userId != deptHeadId) {
      result.add(
        ApprovalLineResponse(
          apprSeq = 0,
          apprPersonEmpNo = deptHeadId ?: "",
        )
      )
    }

     result.sortedBy { it.apprSeq }.mapIndexed { idx, it ->
         ApprovalLineResponse(
             apprSeq = idx + 1,
             apprPersonEmpNo = it.apprPersonEmpNo
         )
     }

    return result.sortedBy { it.apprSeq }.asFlow()
  }
}