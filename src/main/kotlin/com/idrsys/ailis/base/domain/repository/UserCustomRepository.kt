package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.application.dto.request.UserSearchCommand
import com.idrsys.ailis.base.domain.model.User
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Pageable
import org.springframework.data.r2dbc.repository.Query

interface UserCustomRepository {

    suspend fun save(user: User): User

    suspend fun findById(userId: String): User?

    suspend fun existsById(userId: String): Boolean

    fun findByUserNm(userNm: String): Flow<User>

    fun findByDeptCd(deptCd: String): Flow<User>

    fun findByEmailAddr(emailAddr: String): Flow<User>

    suspend fun existsByUserId(userId: String): Boolean

    suspend fun existsByEmailAddr(emailAddr: String): Boolean

    @Query("""
        SELECT * FROM base_scm.cco_user
        WHERE (CAST(:#{#command.useYn} AS CHAR) IS NULL OR use_yn = CAST(:#{#command.useYn} AS CHAR))
        AND (:#{#command.keyword} IS NULL OR
             CASE :#{#command.searchType.toString()}
                 WHEN 'ALL' THEN (user_nm LIKE '%' || :#{#command.keyword} || '%'
                                  OR email_addr LIKE '%' || :#{#command.keyword} || '%'
                                  OR dept_cd LIKE '%' || :#{#command.keyword} || '%')
                 WHEN 'USER_NAME' THEN user_nm LIKE '%' || :#{#command.keyword} || '%'
                 WHEN 'EMAIL' THEN email_addr LIKE '%' || :#{#command.keyword} || '%'
                 WHEN 'DEPT_CODE' THEN dept_cd = :#{#command.keyword}
                 ELSE true
             END)
        AND del_yn = 'N'
        ORDER BY user_id
        LIMIT :#{#pageable.pageSize} OFFSET :#{#pageable.offset}
    """)
    fun findAll(command: UserSearchCommand, pageable: Pageable): Flow<User>
}
