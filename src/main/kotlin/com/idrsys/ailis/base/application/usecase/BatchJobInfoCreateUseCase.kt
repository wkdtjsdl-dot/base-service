package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.batchjob.BatchJobInfoCreateCommand
import com.idrsys.ailis.base.domain.model.BatchJobInfo
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin

interface BatchJobInfoCreateUseCase {
    suspend fun createBatchJobInfo(command: BatchJobInfoCreateCommand, authUser: AuthenticationAdmin): BatchJobInfo
}
