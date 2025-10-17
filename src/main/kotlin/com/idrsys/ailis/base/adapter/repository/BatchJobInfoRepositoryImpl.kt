package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.dto.request.batchjob.BatchJobInfoSearchParam
import com.idrsys.ailis.base.application.required.repository.BatchJobInfoRepository
import com.idrsys.ailis.base.domain.model.BatchJobInfo
import com.idrsys.ailis.base.generated.jooq.Tables.CSY_BATCH_JOB_INFO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.reactive.asFlow
import org.jooq.Condition
import org.jooq.DSLContext
import org.jooq.Record14
import org.jooq.SelectSeekStep1
import org.jooq.impl.DSL
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.r2dbc.core.awaitSingle
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface BatchJobInfoDataRepository : CoroutineCrudRepository<BatchJobInfo, Long> {
    fun findByUseYn(useYn: Boolean): Flow<BatchJobInfo>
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
        val content = selectBatchJobInfos(searchParam, pageable).toList()

        return PageImpl(content, pageable, totalElements)
    }

    override suspend fun searchBatchJobInfos(searchParam: BatchJobInfoSearchParam): Flow<BatchJobInfo> =
        selectBatchJobInfos(searchParam)

    private suspend fun countBatchJobInfos(searchParam: BatchJobInfoSearchParam): Long {
        val countQuery = dslContext
            .selectCount()
            .from(CSY_BATCH_JOB_INFO)
            .where(buildCondition(searchParam))

        var bindQuery = databaseClient.sql(countQuery.sql)
            .bind("useYn", true)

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

    private fun selectBatchJobInfos(searchParam: BatchJobInfoSearchParam, pageable: Pageable? = null): Flow<BatchJobInfo> {
        val query = if (pageable != null) {
            makeSelectQuery(searchParam)
                .limit(DSL.param("pageSize", pageable.pageSize))
                .offset(DSL.param("pageOffset", pageable.offset.toInt()))
        } else {
            makeSelectQuery(searchParam)
        }

        var bindQuery = databaseClient.sql(query.sql)
            .bind("useYn", true)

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

        pageable?.run {
            bindQuery = bindQuery
                .bind("pageSize", pageable.pageSize)
                .bind("pageOffset", pageable.offset)
        }

        return bindQuery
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
                    picId = row["pic_id"] as String?,
                    dupRunYn = row["dup_run_yn"] as Boolean,
                    useYn = row["use_yn"] as Boolean,
                    creator = row["creator"] as String,
                    createDtime = (row["create_dtime"] as LocalDateTime),
                    updater = row["updater"] as String,
                    updateDtime = (row["update_dtime"] as LocalDateTime)
                )
            }
            .asFlow()
    }

    private fun makeSelectQuery(searchParam: BatchJobInfoSearchParam): SelectSeekStep1<Record14<Long?, String?, String?, String?, String?, String?, String?, String?, Boolean?, Boolean?, String?, LocalDateTime?, String?, LocalDateTime?>?, Long?> =
        dslContext
            .select(
                CSY_BATCH_JOB_INFO.BATCH_JOB_ID,
                CSY_BATCH_JOB_INFO.BATCH_JOB_NM,
                CSY_BATCH_JOB_INFO.BZ_DIV_CD,
                CSY_BATCH_JOB_INFO.BATCH_JOB_DESC,
                CSY_BATCH_JOB_INFO.JOB_ID,
                CSY_BATCH_JOB_INFO.BATCH_TYPE_CD,
                CSY_BATCH_JOB_INFO.RUN_SCHE,
                CSY_BATCH_JOB_INFO.PIC_ID,
                CSY_BATCH_JOB_INFO.DUP_RUN_YN,
                CSY_BATCH_JOB_INFO.USE_YN,
                CSY_BATCH_JOB_INFO.CREATOR,
                CSY_BATCH_JOB_INFO.CREATE_DTIME,
                CSY_BATCH_JOB_INFO.UPDATER,
                CSY_BATCH_JOB_INFO.UPDATE_DTIME
            )
            .from(CSY_BATCH_JOB_INFO)
            .where(buildCondition(searchParam))
            .orderBy(CSY_BATCH_JOB_INFO.BATCH_JOB_ID.asc())

    private fun buildCondition(searchParam: BatchJobInfoSearchParam): Condition {
        // 기본 조건 설정
        var conditions = CSY_BATCH_JOB_INFO.USE_YN.eq(DSL.param("useYn", true))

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
