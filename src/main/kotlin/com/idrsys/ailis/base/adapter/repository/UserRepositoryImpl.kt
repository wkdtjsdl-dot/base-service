package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.adapter.persistence.mapper.toUser
import com.idrsys.ailis.base.application.dto.request.user.UserSearchParam
import com.idrsys.ailis.base.domain.model.User
import com.idrsys.ailis.base.application.required.repository.UserCustomRepository
import com.idrsys.ailis.base.generated.jooq.tables.CcoUser.CCO_USER
import kotlinx.coroutines.reactive.awaitSingle
import org.jooq.Condition
import org.jooq.DSLContext
import org.springframework.data.domain.Pageable
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository

@Repository
interface UserDataRepository : CoroutineCrudRepository<User, String>

@Repository
class UserRepositoryImpl(
    private val userDataRepository: UserDataRepository,
    private val dslContext: DSLContext,
    private val databaseClient: DatabaseClient
) : UserCustomRepository {

    override suspend fun save(user: User): User {
        return userDataRepository.save(user)
    }

    override suspend fun findById(userId: String): User? {
        return userDataRepository.findById(userId)
    }

    override suspend fun existsById(userId: String): Boolean {
        return userDataRepository.existsById(userId)
    }

    override suspend fun countUsers(searchParam: UserSearchParam): Long {
        val conditions = buildConditions(searchParam)
        val query = dslContext.selectCount()
            .from(CCO_USER)
            .where(conditions)

        var sql = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { i, v -> sql = sql.bind(i, v) }

        return sql
            .map { row, _ -> row.get(0, java.lang.Long::class.java)!!.toLong() }
            .one()
            .awaitSingle()
    }

    override suspend fun findUsers(searchParam: UserSearchParam, pageable: Pageable): List<User> {
        val conditions = buildConditions(searchParam)
        val query = dslContext.selectFrom(CCO_USER)
            .where(conditions)
            .orderBy(CCO_USER.USER_ID.asc())
            .limit(pageable.pageSize)
            .offset(pageable.offset.toInt())

        var sql = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { i, v -> sql = sql.bind(i, v) }

        return sql
            .map { row, _ -> row.toUser() }
            .all()
            .collectList()
            .awaitSingle()
    }

    private fun buildConditions(searchParam: UserSearchParam): List<Condition> {
        return listOfNotNull(
            searchParam.userNm?.takeIf { it.isNotBlank() }?.let { CCO_USER.USER_NM.likeIgnoreCase("%$it%") },
            searchParam.emailAddr?.takeIf { it.isNotBlank() }?.let { CCO_USER.EMAIL_ADDR.likeIgnoreCase("%$it%") },
            searchParam.deptCds?.takeIf { it.isNotEmpty() }?.let { CCO_USER.DEPT_CD.`in`(it) },
            searchParam.useYN?.let { CCO_USER.USE_YN.eq(it) }
        )
    }
}

