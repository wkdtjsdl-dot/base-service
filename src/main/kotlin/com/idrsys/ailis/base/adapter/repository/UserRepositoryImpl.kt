package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.domain.model.User
import com.idrsys.ailis.base.domain.repository.UserCustomRepository
import kotlinx.coroutines.flow.Flow
import org.springframework.data.repository.Repository

@org.springframework.stereotype.Repository
interface UserDataRepository : Repository<User, String>, UserCustomRepository
