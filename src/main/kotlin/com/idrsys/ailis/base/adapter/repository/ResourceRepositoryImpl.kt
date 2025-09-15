package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.domain.model.Resource
import com.idrsys.ailis.base.domain.repository.ResourceCustomRepository
import com.idrsys.ailis.base.domain.vo.AuditVo
import com.idrsys.ailis.base.generated.jooq.tables.CsyResource.CSY_RESOURCE
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.reactive.asFlow
import org.jooq.DSLContext
import org.jooq.impl.DSL
import org.jooq.impl.DSL.orderBy
import org.jooq.impl.DSL.param
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.data.repository.Repository
import org.springframework.r2dbc.core.DatabaseClient
import java.time.OffsetDateTime
import java.time.ZonedDateTime

@org.springframework.stereotype.Repository
interface ResourceRepository : Repository<Resource, Long>, ResourceCustomRepository {
    suspend fun save(resource: Resource): Resource

    suspend fun findById(resourceId: Long): Resource?
}

class ResourceRepositoryImpl(
    private val dslContext: DSLContext,
    private val databaseClient: DatabaseClient
) : ResourceCustomRepository {

    override fun findResourceAuthoritiesWithConditions(resourceType: String): Flow<Resource> {
        val query = dslContext
            .select(
                CSY_RESOURCE.RESOURCE_ID,
                CSY_RESOURCE.RESOURCE_NM,
                CSY_RESOURCE.RESOURCE_TYPE_CD,
                CSY_RESOURCE.PATH,
                CSY_RESOURCE.DEPTH,
                CSY_RESOURCE.SELECTOR,
                CSY_RESOURCE.METHOD,
                CSY_RESOURCE.AUTH_CD,
                CSY_RESOURCE.USE_YN,
                CSY_RESOURCE.DEL_YN,
                CSY_RESOURCE.CREATER,
                CSY_RESOURCE.CREATE_DTIME,
                CSY_RESOURCE.UPDATER,
                CSY_RESOURCE.UPDATE_DTIME
            )
            .from(CSY_RESOURCE)
            .where(
                CSY_RESOURCE.RESOURCE_TYPE_CD.eq(DSL.param("resourceTypeCd", resourceType))
                    .and(CSY_RESOURCE.DEL_YN.eq(DSL.param("delYn", "N")))
            )
            .orderBy(
                CSY_RESOURCE.DEPTH.desc(),
                CSY_RESOURCE.PATH.desc(),
                CSY_RESOURCE.METHOD.asc()
            )

//        return dbClientSpec
//        val select =  databaseClient.sql(query.sql)
//            .bind("resourceTypeCd", resourceType)
//            .bind("delYn", "N")

        return databaseClient.sql(query.sql)
            .bind("resourceTypeCd", resourceType)
            .bind("delYn", "N")
            .fetch()
            .all()
            .map { row ->
                Resource(
                    resourceId = row["resource_id"] as Long,
                    resourceNm = row["resource_nm"] as String,
                    resourceTypeCd = row["resource_type_cd"] as String,
                    path = row["path"] as  String,
                    depth = row["depth"] as Int,
                    selector = row["selector"] as String?,
                    method = row["method"] as String?,
                    authCd = row["auth_cd"] as String,
                    useYn = row["use_yn"] as String,
                    delYn = row["del_yn"] as String,
                    auditInfo = AuditVo(
                        creater = row["creater"] as String,
                        createDtime = (row["create_dtime"] as OffsetDateTime).toZonedDateTime(),
                        updater = row["updater"] as String,
                        updateDtime = (row["update_dtime"] as OffsetDateTime).toZonedDateTime()
                    )
                )
            }
//            .all()
            .asFlow()
    }
}
