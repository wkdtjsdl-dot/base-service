package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.dto.request.BatchJobInfoSearchParam
import com.idrsys.ailis.base.domain.model.BatchJobInfo
import com.idrsys.ailis.base.application.required.BatchJobInfoRepository
import com.idrsys.ailis.base.generated.jooq.Tables.CSY_BATCH_JOB_INFO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactive.awaitSingle
import org.jooq.Condition
import org.jooq.DSLContext
import org.jooq.impl.DSL
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.r2dbc.core.awaitSingle
import org.springframework.stereotype.Repository
import java.time.OffsetDateTime

@Repository
interface BatchJobInfoDataRepository : CoroutineCrudRepository<BatchJobInfo, Long> {
    fun findByUseYn(useYn: String): Flow<BatchJobInfo>
    fun findByBatchTypeCd(batchTypeCd: String): Flow<BatchJobInfo>
}

@Repository
class BatchJobInfoRepositoryImpl(
    private val batchJobInfoDataRepository: BatchJobInfoDataRepository,
    private val dslContext: DSLContext,
    private val databaseClient: DatabaseClient
) : BatchJobInfoRepository {

    override suspend fun save(batchJobInfo: BatchJobInfo): BatchJobInfo = batchJobInfoDataRepository.save(batchJobInfo)

    override suspend fun findById(batchJobId: Long): BatchJobInfo? = batchJobInfoDataRepository.findById(batchJobId)

    override suspend fun existsById(batchJobId: Long): Boolean = batchJobInfoDataRepository.existsById(batchJobId)

    override suspend fun searchBatchJobInfosPaged(searchParam: BatchJobInfoSearchParam, pageable: Pageable): Page<BatchJobInfo> {
        val totalElements = countBatchJobInfos(searchParam)
        val content = searchBatchJobInfos(searchParam, pageable).toList()

        return PageImpl(content, pageable, totalElements)
    }

    private suspend fun countBatchJobInfos(searchParam: BatchJobInfoSearchParam): Long {
        val countQuery = dslContext
            .selectCount()
            .from(CSY_BATCH_JOB_INFO)
            .where(buildCondition(searchParam))

        var bindQuery = databaseClient.sql(countQuery.sql)
            .bind("delYn", "N")
            .bind("useYn", "Y")

        // 파라미터 바인딩
        searchParam.batchJobNm?.let { batchJobNm ->
            bindQuery = bindQuery.bind("batchJobNmKeyword", "%$batchJobNm%")
        }

        searchParam.bzDivCd?.let { bzDivCd ->
            bindQuery = bindQuery.bind("bzDivCd", bzDivCd)
        }

        searchParam.batchTypeCd?.let { batchTypeCd ->
            bindQuery = bindQuery.bind("batchTypeCd", batchTypeCd)
        }

        return bindQuery
            .fetch()
            .awaitSingle()
            .get("count").toString().toLong()
    }

    private fun searchBatchJobInfos(searchParam: BatchJobInfoSearchParam, pageable: Pageable): Flow<BatchJobInfo> {
        val query = dslContext
            .select(
                CSY_BATCH_JOB_INFO.BATCH_JOB_ID,
                CSY_BATCH_JOB_INFO.BATCH_JOB_NM,
                CSY_BATCH_JOB_INFO.BZ_DIV_CD,
                CSY_BATCH_JOB_INFO.BATCH_JOB_DESC,
                CSY_BATCH_JOB_INFO.JOB_ID,
                CSY_BATCH_JOB_INFO.BATCH_TYPE_CD,
                CSY_BATCH_JOB_INFO.RUN_SCHE,
                CSY_BATCH_JOB_INFO.CHARGE_ID,
                CSY_BATCH_JOB_INFO.DUP_RUN_YN,
                CSY_BATCH_JOB_INFO.USE_YN,
                CSY_BATCH_JOB_INFO.DEL_YN,
                CSY_BATCH_JOB_INFO.CREATER,
                CSY_BATCH_JOB_INFO.CREATE_DTIME,
                CSY_BATCH_JOB_INFO.UPDATER,
                CSY_BATCH_JOB_INFO.UPDATE_DTIME
            )
            .from(CSY_BATCH_JOB_INFO)
            .where(buildCondition(searchParam))
            .orderBy(CSY_BATCH_JOB_INFO.BATCH_JOB_ID.asc())
            .limit(DSL.param("pageSize", pageable.pageSize))
            .offset(DSL.param("pageOffset", pageable.offset.toInt()))

        var bindQuery = databaseClient.sql(query.sql)
            .bind("delYn", "N")
            .bind("useYn", "Y")

        // 파라미터 바인딩
        searchParam.batchJobNm?.let { batchJobNm ->
            bindQuery = bindQuery.bind("batchJobNmKeyword", "%$batchJobNm%")
        }

        searchParam.bzDivCd?.let { bzDivCd ->
            bindQuery = bindQuery.bind("bzDivCd", bzDivCd)
        }

        searchParam.batchTypeCd?.let { batchTypeCd ->
            bindQuery = bindQuery.bind("batchTypeCd", batchTypeCd)
        }

        return bindQuery
            .bind("pageSize", pageable.pageSize)
            .bind("pageOffset", pageable.offset.toInt())
            .fetch()
            .all()
            .map { row ->
                BatchJobInfo(
                    batchJobId = row["batch_job_id"] as Long?,
                    batchJobNm = row["batch_job_nm"] as String,
                    bzDivCd = row["bz_div_cd"] as String?,
                    batchJobDesc = row["batch_job_desc"] as String?,
                    jobId = row["job_id"] as String?,
                    batchTypeCd = row["batch_type_cd"] as String,
                    runSche = row["run_sche"] as String?,
                    chargeId = row["charge_id"] as String?,
                    dupRunYn = row["dup_run_yn"] as String,
                    useYn = row["use_yn"] as String,
                    delYn = row["del_yn"] as String,
                    creater = row["creater"] as String,
                    createDtime = (row["create_dtime"] as OffsetDateTime).toZonedDateTime(),
                    updater = row["updater"] as String,
                    updateDtime = (row["update_dtime"] as OffsetDateTime).toZonedDateTime()
                )
            }
            .asFlow()
    }

    private fun buildCondition(searchParam: BatchJobInfoSearchParam): Condition {
        // 기본 조건 설정
        var conditions = CSY_BATCH_JOB_INFO.DEL_YN.eq(DSL.param("delYn", "N"))
            .and(CSY_BATCH_JOB_INFO.USE_YN.eq(DSL.param("useYn", "Y")))

        // 검색 조건 추가
        searchParam.batchJobNm?.let { batchJobNm ->
            conditions =
                conditions.and(CSY_BATCH_JOB_INFO.BATCH_JOB_NM.like(DSL.param("batchJobNmKeyword", "%$batchJobNm%")))
        }

        searchParam.bzDivCd?.let { bzDivCd ->
            conditions = conditions.and(CSY_BATCH_JOB_INFO.BZ_DIV_CD.eq(DSL.param("bzDivCd", bzDivCd)))
        }

        searchParam.batchTypeCd?.let { batchTypeCd ->
            conditions = conditions.and(CSY_BATCH_JOB_INFO.BATCH_TYPE_CD.eq(DSL.param("batchTypeCd", batchTypeCd)))
        }
        return conditions
    }

}
