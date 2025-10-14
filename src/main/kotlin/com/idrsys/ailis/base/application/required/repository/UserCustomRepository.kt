package com.idrsys.ailis.base.application.required.repository

import com.idrsys.ailis.base.generated.jooq.tables.records.CcoUserRecord
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable

interface UserCustomRepository {
    suspend fun findById(userId: String): CcoUserRecord?
    suspend fun incrementLoginFailNum(userId: String, lockThreshold: Int): CcoUserRecord?
    suspend fun clearLoginFailNum(userId: String): CcoUserRecord?
    suspend fun findPageByDeptCdIn(deptCds: List<String>, pageable: Pageable): Page<CcoUserRecord>
}
