package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.adapter.persistence.mapper.toApprovalLine
import com.idrsys.ailis.base.application.dto.request.approvalLine.ApprovalLineSearchParam
import com.idrsys.ailis.base.application.required.repository.ApprovalLineCustomRepository
import com.idrsys.ailis.base.domain.model.ApprovalLine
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
  override suspend fun findBy(param: ApprovalLineSearchParam, user: User): Flow<ApprovalLine> {
    val baseCondition = CCO_APPR_LINE.APPR_DOC_TYPE_CD.eq(param.apprDocTypeCd).and(
        CCO_APPR_LINE.APPR_PERSON_EMP_NO.ne(user.userId)
    )

    val query = dslContext.selectFrom(CCO_APPR_LINE)
      .where(baseCondition)

    var sql = databaseClient.sql(query.sql)

    // bindValues 처리 (필수)
    query.bindValues.forEachIndexed { i, v ->
      sql = sql.bind(i, v)
    }

    return sql
      .map { row, _ ->
          row.toApprovalLine()
      }
      .all()
      .asFlow()
  }
}