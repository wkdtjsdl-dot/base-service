package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.required.repository.ApprovalLineUserCustomRepository
import com.idrsys.ailis.base.generated.jooq.tables.CcoUser.CCO_USER
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.jooq.DSLContext
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository

@Repository
class ApprovalLineUserRepositoryImpl(
  private val dslContext: DSLContext,
  private val databaseClient: DatabaseClient,
) : ApprovalLineUserCustomRepository {
  override suspend fun findByJbpoCdAndDeptCd(jbpoCd: String, dept: String): String? {
    val query = dslContext
      .select(CCO_USER.USER_ID)
      .from(CCO_USER)
      .where(CCO_USER.JBPO_CD.eq(jbpoCd))
      .and(CCO_USER.DEPT_CD.eq(dept))

    var sql = databaseClient.sql(query.sql)

    // jOOQ bindValues 처리
    query.bindValues.forEachIndexed { i, v ->
      sql = sql.bind(i, v)
    }

    return sql
      .map { row, _ ->
        row.get("user_id", String::class.java)
      }
      .one()   // 단일 값 조회
      .awaitSingleOrNull()   // suspend 방식으로 변환
  }
}
