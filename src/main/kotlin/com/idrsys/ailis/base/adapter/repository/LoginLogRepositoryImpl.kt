package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.domain.model.LoginLog
import com.idrsys.ailis.base.application.required.repository.LoginLogCustomRepository
import org.springframework.data.repository.Repository

@org.springframework.stereotype.Repository
interface LoginLogDataRepository : Repository<LoginLog, Long>, LoginLogCustomRepository
