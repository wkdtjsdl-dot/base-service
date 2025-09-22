package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.dto.request.UserSearchParam
import com.idrsys.ailis.base.domain.model.User
import com.idrsys.ailis.base.domain.repository.UserCustomRepository
import com.idrsys.ailis.base.generated.jooq.tables.CcoUser.CCO_USER
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactive.awaitSingle
import org.jooq.DSLContext
import org.jooq.impl.DSL
import org.springframework.data.domain.Pageable
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository
import java.time.LocalDate
import java.time.OffsetDateTime

@Repository
interface UserDataRepository : CoroutineCrudRepository<User, String>

@Repository
class UserRepositoryImpl(
    private val r2dbcEntityTemplate: R2dbcEntityTemplate,
    private val userDataRepository: UserDataRepository,
    private val dslContext: DSLContext,
    private val databaseClient: DatabaseClient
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

    override fun findAll(searchParam: UserSearchParam, pageable: Pageable): Flow<User> {
        // 기본 조건 설정
        var conditions = CCO_USER.DEL_YN.eq(DSL.param("delYn", "N"))

        // useYn 조건 추가
        searchParam.useYn?.let { useYn ->
            conditions = conditions.and(CCO_USER.USE_YN.eq(DSL.param("useYn", useYn.toString())))
        }

        // 검색 키워드 조건 추가
        searchParam.keyword?.let { keyword ->
            val searchCondition = when (searchParam.searchType) {
                UserSearchParam.SearchType.USER_NAME ->
                    CCO_USER.USER_NM.like(DSL.param("userNmKeyword", "%$keyword%"))
                UserSearchParam.SearchType.EMAIL ->
                    CCO_USER.EMAIL_ADDR.like(DSL.param("emailKeyword", "%$keyword%"))
                UserSearchParam.SearchType.DEPT_CODE ->
                    CCO_USER.DEPT_CD.eq(DSL.param("deptCdKeyword", keyword))
                UserSearchParam.SearchType.ALL ->
                    CCO_USER.USER_NM.like(DSL.param("allUserNmKeyword", "%$keyword%"))
                        .or(CCO_USER.EMAIL_ADDR.like(DSL.param("allEmailKeyword", "%$keyword%")))
                        .or(CCO_USER.DEPT_CD.like(DSL.param("allDeptCdKeyword", "%$keyword%")))
            }
            conditions = conditions.and(searchCondition)
        }

        val query = dslContext
            .select(
                CCO_USER.USER_ID,
                CCO_USER.USER_NM,
                CCO_USER.DEPT_CD,
                CCO_USER.EMP_NO,
                CCO_USER.LANG_TYPE_CD,
                CCO_USER.NATN_CD,
                CCO_USER.USER_ENG_NM,
                CCO_USER.OFPO_CD,
                CCO_USER.JBPO_CD,
                CCO_USER.EMAIL_ADDR,
                CCO_USER.BZ_MOBL_PHNO,
                CCO_USER.MOBL_PHNO,
                CCO_USER.OFFC_TEL_NO,
                CCO_USER.OFFC_EXTN_TEL_NO,
                CCO_USER.EMPL_DIV_CD,
                CCO_USER.USER_STAT,
                CCO_USER.PSWD,
                CCO_USER.PSWD_CHNG_DT,
                CCO_USER.PSWD_INTL_YN,
                CCO_USER.LOGIN_FAIL_NUM,
                CCO_USER.LAST_LOGIN_DTIME,
                CCO_USER.ECNY_DT,
                CCO_USER.LCNY_DT,
                CCO_USER.BASIC_ROLE_CD,
                CCO_USER.ADD_ROLE_LST,
                CCO_USER.REMARK,
                CCO_USER.USE_YN,
                CCO_USER.DEL_YN,
                CCO_USER.CREATER,
                CCO_USER.CREATE_DTIME,
                CCO_USER.UPDATER,
                CCO_USER.UPDATE_DTIME
            )
            .from(CCO_USER)
            .where(conditions)
            .orderBy(CCO_USER.USER_ID.asc())
            .limit(DSL.param("pageSize", pageable.pageSize))
            .offset(DSL.param("pageOffset", pageable.offset.toInt()))

        var bindQuery = databaseClient.sql(query.sql)
            .bind("delYn", "N")

        // 파라미터 바인딩
        searchParam.useYn?.let { useYn ->
            bindQuery = bindQuery.bind("useYn", useYn.toString())
        }

        searchParam.keyword?.let { keyword ->
            when (searchParam.searchType) {
                UserSearchParam.SearchType.USER_NAME ->
                    bindQuery = bindQuery.bind("userNmKeyword", "%$keyword%")
                UserSearchParam.SearchType.EMAIL ->
                    bindQuery = bindQuery.bind("emailKeyword", "%$keyword%")
                UserSearchParam.SearchType.DEPT_CODE ->
                    bindQuery = bindQuery.bind("deptCdKeyword", keyword)
                UserSearchParam.SearchType.ALL -> {
                    bindQuery = bindQuery
                        .bind("allUserNmKeyword", "%$keyword%")
                        .bind("allEmailKeyword", "%$keyword%")
                        .bind("allDeptCdKeyword", "%$keyword%")
                }
            }
        }

        return bindQuery
            .bind("pageSize", pageable.pageSize)
            .bind("pageOffset", pageable.offset.toInt())
            .fetch()
            .all()
            .map { row ->
                User(
                    userId = row["user_id"] as String,
                    userNm = row["user_nm"] as String,
                    deptCd = row["dept_cd"] as String?,
                    empNo = row["emp_no"] as String?,
                    langTypeCd = row["lang_type_cd"] as String?,
                    natnCd = row["natn_cd"] as String?,
                    userEngNm = row["user_eng_nm"] as String?,
                    ofpoCd = row["ofpo_cd"] as String?,
                    jbpoCd = row["jbpo_cd"] as String?,
                    emailAddr = row["email_addr"] as String?,
                    bzMoblPhno = row["bz_mobl_phno"] as String?,
                    moblPhno = row["mobl_phno"] as String?,
                    offcTelNo = row["offc_tel_no"] as String?,
                    offcExtnTelNo = row["offc_extn_tel_no"] as String?,
                    emplDivCd = row["empl_div_cd"] as String,
                    userStat = row["user_stat"] as String,
                    pswd = row["pswd"] as String?,
                    pswdChngDt = (row["pswd_chng_dt"] as OffsetDateTime?)?.toLocalDateTime(),
                    pswdIntlYn = (row["pswd_intl_yn"] as String).first(),
                    loginFailNum = row["login_fail_num"] as Int,
                    lastLoginDtime = (row["last_login_dtime"] as OffsetDateTime?)?.toLocalDateTime(),
                    ecnyDt = row["ecny_dt"] as LocalDate,
                    lcnyDt = row["lcny_dt"] as LocalDate?,
                    basicRoleCd = row["basic_role_cd"] as String,
                    addRoleLst = row["add_role_lst"] as String?,
                    remark = row["remark"] as String?,
                    useYn = (row["use_yn"] as String).first(),
                    delYn = (row["del_yn"] as String).first(),
                    creater = row["creater"] as String,
                    createDtime = (row["create_dtime"] as OffsetDateTime).toZonedDateTime(),
                    updater = row["updater"] as String,
                    updateDtime = (row["update_dtime"] as OffsetDateTime).toZonedDateTime()
                )
            }
            .asFlow()
    }
}
