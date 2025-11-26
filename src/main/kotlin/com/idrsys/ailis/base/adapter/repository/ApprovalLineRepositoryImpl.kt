package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.dto.request.approvalLine.ApprovalLineSearchParam
import com.idrsys.ailis.base.application.required.repository.ApprovalLineCustomRepository
import com.idrsys.ailis.base.domain.model.ApprovalLineSearch
import com.idrsys.ailis.base.domain.model.User
import com.idrsys.ailis.base.generated.jooq.tables.CcoApprLine.CCO_APPR_LINE
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import org.jooq.DSLContext
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository

@Repository
class ApprovalLineRepositoryImpl (
  private val dslContext: DSLContext,
  private val databaseClient: DatabaseClient,
) : ApprovalLineCustomRepository {
  override suspend fun findBy(param: ApprovalLineSearchParam, user: User): Flow<ApprovalLineSearch> {
    val baseCondition = CCO_APPR_LINE.APPR_DOC_TYPE_CD.eq(param.apprDocTypeCd)

    val query = dslContext.select(CCO_APPR_LINE.asterisk())
      .from(CCO_APPR_LINE)
      .where(when (user.jbpoCd) {
        "JP_TL" -> {
          // 팀장: 문서 유형 필터만
          baseCondition
        }
        "JP_DH" -> {
          // 본부장: 본인 제외
          baseCondition.and(
            CCO_APPR_LINE.APPR_PERSON_EMP_NO.ne(user.userId)
          )
        }
        else -> {
          // 사원: 문서 유형 필터만 (팀장은 DB에 추가되어 있음)
          baseCondition
        }
      })

    var sql = databaseClient.sql(query.sql)

    // bindValues 처리 (필수)
    query.bindValues.forEachIndexed { i, v ->
      sql = sql.bind(i, v)
    }

    return sql
      .map { row, _ ->
        ApprovalLineSearch(
          apprSeq = row.get("appr_seq", Int::class.java)!!,
          apprPersonEmpNo = row.get("appr_person_emp_no", String::class.java)!!
        )
      }
      .all()
      .asFlow()
  }
}