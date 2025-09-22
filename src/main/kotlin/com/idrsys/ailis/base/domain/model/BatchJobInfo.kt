package com.idrsys.ailis.base.domain.model

import com.idrsys.ailis.base.infrastructure.config.UuidGeneratedId
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table
import java.time.LocalDateTime

@Table("base_scm.csy_batch_job_info")
class BatchJobInfo(
    batchJobId: Long? = null,
    batchJobNm: String,
    bzDivCd: String?,
    batchJobDesc: String?,
    jobId: String?,
    batchTypeCd: String,
    runSche: String?,
    chargeId: String?,
    dupRunYn: String = "Y",
    useYn: String = "Y",
    delYn: String = "N",
    creater: String,
    createDtime: LocalDateTime,
    updater: String,
    updateDtime: LocalDateTime
) {
    @Id
    @UuidGeneratedId(idFieldName = "batchJobId")
    @Column("batch_job_id")
    val batchJobId: Long? = batchJobId

    @Column("batch_job_nm")
    var batchJobNm: String = batchJobNm
        private set

    @Column("bz_div_cd")
    var bzDivCd: String? = bzDivCd
        private set

    @Column("batch_job_desc")
    var batchJobDesc: String? = batchJobDesc
        private set

    @Column("job_id")
    var jobId: String? = jobId
        private set

    @Column("batch_type_cd")
    var batchTypeCd: String = batchTypeCd
        private set

    @Column("run_sche")
    var runSche: String? = runSche
        private set

    @Column("charge_id")
    var chargeId: String? = chargeId
        private set

    @Column("dup_run_yn")
    var dupRunYn: String = dupRunYn
        private set

    @Column("use_yn")
    var useYn: String = useYn
        private set

    @Column("del_yn")
    var delYn: String = delYn
        private set

    @Column("creater")
    var creater: String = creater
        private set

    @Column("create_dtime")
    var createDtime: LocalDateTime = createDtime
        private set

    @Column("updater")
    var updater: String = updater
        private set

    @Column("update_dtime")
    var updateDtime: LocalDateTime = updateDtime
        private set
}
