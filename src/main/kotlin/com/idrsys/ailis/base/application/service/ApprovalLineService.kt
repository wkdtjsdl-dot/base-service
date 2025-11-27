package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.approvalLine.ApprovalLineSearchParam
import com.idrsys.ailis.base.application.dto.response.ApprovalLineResponse
import com.idrsys.ailis.base.application.required.repository.ApprovalLineCustomRepository
import com.idrsys.ailis.base.application.required.repository.DepartmentCustomRepository
import com.idrsys.ailis.base.application.required.repository.UserCustomRepository
import com.idrsys.ailis.base.application.usecase.ApprovalLineUseCase
import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.ailis.base.domain.model.User
import kotlinx.coroutines.flow.*
import org.springframework.stereotype.Service

@Service
class ApprovalLineService (
  private val approvalLineRepository: ApprovalLineCustomRepository,
  private val userRepository: UserCustomRepository,
  private val deptRepository: DepartmentCustomRepository,
) : ApprovalLineUseCase {

  override suspend fun findApprovalLines(param: ApprovalLineSearchParam): Flow<ApprovalLineResponse> {
    val requester = getRequester(param.userId) // 사용자 조회
    val dept = getDepartment(requester.deptCd) // 사용자 부서 조회
    val deptHeadId = normalizeDeptHeadId(dept.deptheadId) ?: "" // 부서장 ID 포맷

    // 기본 결재라인 조회 (문서 상세 번호 1일 때만)
    val baseApprovalLines =
      if (param.apprDocDtlNo == "1") {
        approvalLineRepository.findBy(param, requester).toList()
      } else emptyList()

    // 조회한 결제라인 리스트에 추가
    val result = mutableListOf<ApprovalLineResponse>()
    result.addAll(
      baseApprovalLines.map {
        ApprovalLineResponse(
          apprSeq = it.apprSeq, // 정렬용 원본 seq 추가
          apprPersonEmpNo = it.apprPersonEmpNo
        )
      }
    )

    // 문서 상세 번호가 0 or 상신자가 부서장이 아닐 때
    // 부서장 ID 추가
    if (param.apprDocDtlNo == "0" || requester.userId != deptHeadId) {
      result.add(
        ApprovalLineResponse(
          apprSeq = 0, // 정렬용 0 추가
          apprPersonEmpNo = deptHeadId
        )
      )
    }

    return resequence(result).asFlow()
  }

  /** 사용자 조회 */
  private suspend fun getRequester(userId: String?): User {
    return userId?.let { userRepository.findById(it) }
      ?: throw IllegalArgumentException("사용자 없음")
  }

  /** 부서 조회 */
  private suspend fun getDepartment(deptCd: String?): Department {
    return deptCd?.let { deptRepository.findById(it) }
      ?: throw IllegalArgumentException("부서 없음")
  }

  /** 부서장 ID 포맷 (사번 앞 00 제거) */
  private fun normalizeDeptHeadId(deptHeadId: String?): String? =
    deptHeadId?.let {
      if (it.length == 8 && it.startsWith("00")) it.substring(2) else it
    }

  /** 정렬 & 재배치 */
  private fun resequence(
    list: List<ApprovalLineResponse>
  ): List<ApprovalLineResponse> =
    list.sortedBy { it.apprSeq }
      .mapIndexed { index, item ->
        item.copy(apprSeq = index + 1)
      }
}