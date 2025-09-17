package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.dto.request.UserSearchCommand
import com.idrsys.ailis.base.domain.model.User
import com.idrsys.ailis.base.domain.repository.UserCustomRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactive.awaitSingle
import org.springframework.data.domain.Pageable
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.stereotype.Repository

@Repository
interface UserDataRepository : CoroutineCrudRepository<User, String>

@Repository
class UserRepositoryImpl(
    private val r2dbcEntityTemplate: R2dbcEntityTemplate,
    private val userDataRepository: UserDataRepository
) : UserCustomRepository {

    override suspend fun save(user: User): User {
        return if (user.isNew) {
            r2dbcEntityTemplate.insert(user).awaitSingle()
        } else {
            r2dbcEntityTemplate.update(user).awaitSingle()
        }
    }

    override suspend fun findById(userId: String): User? {
        return userDataRepository.findById(userId)
    }

    override suspend fun existsById(userId: String): Boolean {
        return userDataRepository.existsById(userId)
    }

    override fun findByUserNm(userNm: String): Flow<User> {
        return r2dbcEntityTemplate.select(User::class.java)
            .matching(org.springframework.data.relational.core.query.Query.query(
                org.springframework.data.relational.core.query.Criteria.where("user_nm").`is`(userNm)
            ))
            .all()
            .asFlow()
    }

    override fun findByDeptCd(deptCd: String): Flow<User> {
        return r2dbcEntityTemplate.select(User::class.java)
            .matching(org.springframework.data.relational.core.query.Query.query(
                org.springframework.data.relational.core.query.Criteria.where("dept_cd").`is`(deptCd)
            ))
            .all()
            .asFlow()
    }

    override fun findByEmailAddr(emailAddr: String): Flow<User> {
        return r2dbcEntityTemplate.select(User::class.java)
            .matching(org.springframework.data.relational.core.query.Query.query(
                org.springframework.data.relational.core.query.Criteria.where("email_addr").`is`(emailAddr)
            ))
            .all()
            .asFlow()
    }

    override suspend fun existsByUserId(userId: String): Boolean {
        return existsById(userId)
    }

    override suspend fun existsByEmailAddr(emailAddr: String): Boolean {
        return r2dbcEntityTemplate.exists(
            org.springframework.data.relational.core.query.Query.query(
                org.springframework.data.relational.core.query.Criteria.where("email_addr").`is`(emailAddr)
            ),
            User::class.java
        ).awaitSingle()
    }

    override fun findAll(command: UserSearchCommand, pageable: Pageable): Flow<User> {
        val criteria = org.springframework.data.relational.core.query.Criteria.where("del_yn").`is`('N')

        // useYn 조건 추가
        val useYnCriteria = command.useYn?.let { useYn ->
            criteria.and("use_yn").`is`(useYn)
        } ?: criteria

        // 검색 키워드 조건 추가
        val searchCriteria = command.keyword?.let { keyword ->
            when (command.searchType) {
                UserSearchCommand.SearchType.USER_NAME ->
                    useYnCriteria.and("user_nm").like("%$keyword%")
                UserSearchCommand.SearchType.EMAIL ->
                    useYnCriteria.and("email_addr").like("%$keyword%")
                UserSearchCommand.SearchType.DEPT_CODE ->
                    useYnCriteria.and("dept_cd").`is`(keyword)
                UserSearchCommand.SearchType.ALL ->
                    useYnCriteria.and(
                        org.springframework.data.relational.core.query.Criteria.where("user_nm").like("%$keyword%")
                            .or("email_addr").like("%$keyword%")
                            .or("dept_cd").like("%$keyword%")
                    )
            }
        } ?: useYnCriteria

        return r2dbcEntityTemplate.select(User::class.java)
            .matching(
                org.springframework.data.relational.core.query.Query.query(searchCriteria)
                    .sort(org.springframework.data.domain.Sort.by("user_id"))
                    .limit(pageable.pageSize)
                    .offset(pageable.offset)
            )
            .all()
            .asFlow()
    }
}
