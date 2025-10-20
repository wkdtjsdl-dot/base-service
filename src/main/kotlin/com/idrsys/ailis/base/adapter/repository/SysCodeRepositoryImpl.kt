package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.dto.request.system.SysCodeSearchParam
import com.idrsys.ailis.base.application.required.repository.SysCodeCustomRepository
import com.idrsys.ailis.base.domain.model.SysCode
import com.idrsys.ailis.base.generated.jooq.Tables.CSY_SYSTEM_CODE
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactive.awaitFirstOrNull
import org.jooq.DSLContext
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface SysCodeDataRepository : CoroutineCrudRepository<SysCode, String>

@Repository
class SysCodeRepositoryImpl(
    private val sysCodeRepository: SysCodeDataRepository,
    private val dslContext: DSLContext,
    private val databaseClient: DatabaseClient
) : SysCodeCustomRepository {
    override suspend fun save(sysCode: SysCode): SysCode {
        return sysCodeRepository.save(sysCode)
    }

    override suspend fun findById(sysCd: String): SysCode? {
        return sysCodeRepository.findById(sysCd)
    }

    override suspend fun existsById(sysCd: String): Boolean {
        return sysCodeRepository.existsById(sysCd)
    }


    override suspend fun findBySearchParam(param: SysCodeSearchParam, pageable: Pageable): Page<SysCode> {
        val condition = listOfNotNull(
            param.cd?.takeIf { it.isNotBlank() }?.let { CSY_SYSTEM_CODE.CD.likeIgnoreCase("%$it%") },
            param.cdNm?.takeIf { it.isNotBlank() }?.let { CSY_SYSTEM_CODE.CD_NM .likeIgnoreCase("%$it%") },
            param.cateCd?.takeIf { it.isNotBlank() }?.let { CSY_SYSTEM_CODE.CATE_CD.likeIgnoreCase("%$it%") },
            param.useYN?.let { CSY_SYSTEM_CODE.USE_YN.eq(true) }
        )

        val total: Long = dslContext
            .selectCount()
            .from(CSY_SYSTEM_CODE)
            .where(condition)
            .awaitFirstOrNull()
            ?.value1()?.toLong() ?: 0L

        val query = dslContext.selectFrom(CSY_SYSTEM_CODE)
            .where(condition)
            .orderBy(CSY_SYSTEM_CODE.CREATE_DTIME.desc())
            .limit(pageable.pageSize)
            .offset(pageable.offset.toInt())

        var statement = databaseClient.sql(query.sql)

        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value)
        }

        val content: List<SysCode> = statement.fetch()
            .all()
            .map { row -> toSysCode(row) }
            .asFlow()
            .toList()

        return PageImpl(content, pageable, total)
    }

    override suspend fun findByCateCode(cateCd: String, pageable: Pageable): Page<SysCode> {
        val condition = CSY_SYSTEM_CODE.CATE_CD.eq(cateCd)

        val total: Long = dslContext
            .selectCount()
            .from(CSY_SYSTEM_CODE)
            .where(condition)
            .awaitFirstOrNull()
            ?.value1()?.toLong() ?: 0L

        val query = dslContext.selectFrom(CSY_SYSTEM_CODE)
            .where(condition)
            .orderBy(CSY_SYSTEM_CODE.CD.asc())
            .limit(pageable.pageSize)
            .offset(pageable.offset.toInt())

        var statement = databaseClient.sql(query.sql)

        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value)
        }

        val content: List<SysCode> = statement.fetch()
            .all()
            .map { row -> toSysCode(row) }
            .asFlow()
            .toList()

        return PageImpl(content, pageable, total)
    }

    private fun toSysCode(row: Map<String, Any>): SysCode {
        return SysCode(
            cd = row["cd"] as String,
            cdNm = row["cd_nm"] as String,
            cdDesc = row["cd_desc"] as String?,
            cateCd = row["cate_cd"] as String?,
            depth = row["depth"] as Int,
            upCd = row["up_cd"] as String?,
            sortOrder = (row["sort_order"] as Int),
            etc1 = row["etc1"] as String?,
            etc2 = row["etc2"] as String?,
            etc3 = row["etc3"] as String?,
            remark = row["remark"] as String?,
            useYn = row["use_yn"] as Boolean,
            creator = row["creator"] as String,
            createDtime = row["create_dtime"] as LocalDateTime,
            updater = row["updater"] as String,
            updateDtime = row["update_dtime"] as LocalDateTime
        )
    }
}