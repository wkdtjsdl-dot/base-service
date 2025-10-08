package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.domain.model.ActionLog
import com.idrsys.ailis.base.application.required.repository.ActionLogCustomRepository
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.stereotype.Repository

@Repository
interface ActionLogDataRepository : CoroutineCrudRepository<ActionLog, Long>, ActionLogCustomRepository
