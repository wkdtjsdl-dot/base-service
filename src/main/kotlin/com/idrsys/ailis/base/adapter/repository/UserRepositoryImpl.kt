package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.required.repository.UserCustomRepository
import com.idrsys.ailis.base.generated.jooq.tables.CcoUser.CCO_USER
import com.idrsys.ailis.base.generated.jooq.tables.records.CcoUserRecord
import com.idrsys.reactive.enums.YNEnum
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactive.awaitFirstOrNull
import org.jooq.DSLContext
import org.jooq.impl.DSL.`when`
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Repository

@Repository
class UserRepositoryImpl(
    private val dslContext: DSLContext
) : UserCustomRepository {

    override suspend fun findById(userId: String): CcoUserRecord? {
        return dslContext
            .selectFrom(CCO_USER)
            .where(CCO_USER.USER_ID.eq(userId))
            .limit(1).awaitFirstOrNull()
    }
    override suspend fun incrementLoginFailNum(userId: String, lockThreshold: Int): CcoUserRecord? {
        return dslContext
            .update(CCO_USER)
            .set(CCO_USER.LOGIN_FAIL_NUM, CCO_USER.LOGIN_FAIL_NUM.plus(1))
            .set(CCO_USER.LOGIN_POSS_YN, `when`(CCO_USER.LOGIN_FAIL_NUM.plus(1).ge(lockThreshold), YNEnum.Y.name)
            .otherwise(CCO_USER.LOGIN_POSS_YN))
            .where(CCO_USER.USER_ID.eq(userId))
            .returning()
            .awaitFirstOrNull()
    }
    override suspend fun clearLoginFailNum(userId: String): CcoUserRecord? {
        return dslContext
            .update(CCO_USER)
            .set(CCO_USER.LOGIN_FAIL_NUM, 0)
            .set(CCO_USER.LOGIN_POSS_YN, YNEnum.Y.name)
            .where(CCO_USER.USER_ID.eq(userId))
            .returning()
            .awaitFirstOrNull()
    }
    override suspend fun findPageByDeptCdIn(deptCds: List<String>, pageable: Pageable): Page<CcoUserRecord> {
        if (deptCds.isEmpty()) return PageImpl(emptyList(), pageable, 0)

        val condition = CCO_USER.DEPT_CD.`in`(deptCds)

        val total: Long = dslContext
            .selectCount()
            .from(CCO_USER)
            .where(condition)
            .awaitFirstOrNull()
            ?.value1()?.toLong() ?: 0L

        if (total == 0L) return PageImpl(emptyList(), pageable, 0)

        val content: List<CcoUserRecord> = dslContext
            .selectFrom(CCO_USER)
            .where(condition)
            .limit(pageable.pageSize)
            .offset(pageable.offset.toInt())
            .asFlow()
            .toList()

        return PageImpl(content, pageable, total)
    }

}

