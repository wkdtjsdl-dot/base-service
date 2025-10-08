package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.domain.model.ActionLog
import com.idrsys.ailis.base.application.required.repository.ActionLogCustomRepository
import org.springframework.data.repository.Repository

@org.springframework.stereotype.Repository
interface ActionLogDataRepository : Repository<ActionLog, Long>, ActionLogCustomRepository
