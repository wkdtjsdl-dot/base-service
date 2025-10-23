package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.dto.request.userlog.LoginLogSearchParam
import com.idrsys.ailis.base.application.dto.response.userlog.LoginLogResponse
import com.idrsys.ailis.base.application.required.repository.LoginLogCustomRepository
import com.idrsys.ailis.base.domain.model.LoginLog
import com.idrsys.ailis.base.generated.jooq.tables.CcoUser
import com.idrsys.ailis.base.generated.jooq.tables.CsyLoginLog
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactive.awaitFirstOrNull
import org.jooq.Condition
import org.jooq.DSLContext
import org.jooq.impl.DSL
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository
import java.time.LocalDate
import java.time.LocalDateTime

@Repository
interface LoginLogDataRepository : CoroutineCrudRepository<LoginLog, Long>

@Repository
class LoginLogRepositoryImpl(
    private val loginLogDataRepository: LoginLogDataRepository,
    private val dslContext: DSLContext,
    private val databaseClient: DatabaseClient
) : LoginLogCustomRepository {

    private val CSY_LOGIN_LOG = CsyLoginLog.CSY_LOGIN_LOG
    private val CCO_USER = CcoUser.CCO_USER

    override suspend fun save(loginLog: LoginLog): LoginLog {
        return loginLogDataRepository.save(loginLog)
    }

    override suspend fun findById(loginLogId: Long): LoginLog? {
        return loginLogDataRepository.findById(loginLogId)
    }

    override suspend fun findBySearchParam(param: LoginLogSearchParam, pageable: Pageable, userId: String): Page<LoginLogResponse> {
        val conditions = mutableListOf<Condition>()

        conditions.add(CSY_LOGIN_LOG.USER_ID.eq(userId))
        param.startDate?.takeIf { it.isNotBlank() }?.let {
            val start = LocalDate.parse(it).atStartOfDay()
            conditions.add(CSY_LOGIN_LOG.LOGIN_DTIME.ge(start))
        }

        param.endDate?.takeIf { it.isNotBlank() }?.let {
            val endExclusive = LocalDate.parse(it).plusDays(1).atStartOfDay()
            conditions.add(CSY_LOGIN_LOG.LOGIN_DTIME.lt(endExclusive))
        }
        param.userNm?.takeIf { it.isNotBlank() }?.let {
            conditions.add(CSY_LOGIN_LOG.USER_NM.likeIgnoreCase("%${it}%"))
        }

        val loginCountField = DSL.count().over(DSL.partitionBy(CSY_LOGIN_LOG.USER_ID)).`as`("loginCount")
        val positionField = CCO_USER.OFPO_CD.`as`("position")

        val selectFields = listOf(
            CSY_LOGIN_LOG.LOGIN_LOG_ID,
            CSY_LOGIN_LOG.USER_ID,
            CSY_LOGIN_LOG.DEPT_NM,
            CSY_LOGIN_LOG.USER_NM,
            CSY_LOGIN_LOG.ACCESS_IP_ADDR,
            CSY_LOGIN_LOG.MAC_ADDR,
            CSY_LOGIN_LOG.LOGIN_DTIME,
            CSY_LOGIN_LOG.LOGOUT_DTIME,
            CSY_LOGIN_LOG.CREATOR,
            CSY_LOGIN_LOG.CREATE_DTIME,
            CSY_LOGIN_LOG.UPDATER,
            CSY_LOGIN_LOG.UPDATE_DTIME,
            positionField,
            loginCountField
        )

        val baseQuery = dslContext.select(selectFields)
            .from(CSY_LOGIN_LOG)
            .leftJoin(CCO_USER).on(CSY_LOGIN_LOG.USER_ID.eq(CCO_USER.USER_ID))
            .where(conditions)

        val totalQuery = dslContext.selectCount()
            .from(CSY_LOGIN_LOG)
            .leftJoin(CCO_USER).on(CSY_LOGIN_LOG.USER_ID.eq(CCO_USER.USER_ID))
            .where(conditions)

        var totalStatement = databaseClient.sql(totalQuery.sql)
        totalQuery.bindValues.forEachIndexed { index, value ->
            totalStatement = totalStatement.bind(index, value)
        }

        val total: Long = (totalStatement
            .fetch()
            .one()
            .awaitFirstOrNull()
            ?.get("count") as? Number)?.toLong() ?: 0L

        val contentQuery = baseQuery
            .orderBy(CSY_LOGIN_LOG.LOGIN_DTIME.desc())
            .limit(pageable.pageSize)
            .offset(pageable.offset.toInt())

        var contentStatement = databaseClient.sql(contentQuery.sql)
        contentQuery.bindValues.forEachIndexed { index, value ->
            contentStatement = contentStatement.bind(index, value)
        }

        val content: List<LoginLogResponse> = contentStatement.fetch()
            .all()
            .map { row -> toLoginLogResponse(row) }

            .asFlow()
            .toList()

        return PageImpl(content, pageable, total)
    }

    private fun toLoginLogResponse(row: Map<String, Any>): LoginLogResponse {
        return LoginLogResponse(
            loginLogId = row["login_log_id"] as Long,
            userId = row["user_id"] as String,
            deptNm = row["dept_nm"] as String?,
            userNm = row["user_nm"] as String?,
            accessIpAddr = row["access_ip_addr"] as String?,
            macAddr = row["mac_addr"] as String?,
            loginDtime = row["login_dtime"] as LocalDateTime?,
            logoutDtime = row["logout_dtime"] as LocalDateTime?,
            creator = row["creator"] as String,
            createDtime = row["create_dtime"] as LocalDateTime,
            updater = row["updater"] as String,
            updateDtime = row["update_dtime"] as LocalDateTime,
            position = row["position"] as String?,
            loginCount = (row["loginCount"] as Number).toLong()
        )
    }
}
