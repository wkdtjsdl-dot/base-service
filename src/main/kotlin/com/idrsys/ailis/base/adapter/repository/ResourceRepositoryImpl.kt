package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.domain.model.Resource
import com.idrsys.ailis.base.domain.repository.ResourceRepository
import com.idrsys.ailis.base.generated.jooq.tables.CsyResource.CSY_RESOURCE
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import org.jooq.DSLContext
import org.jooq.impl.DSL
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository
import java.time.OffsetDateTime

@Repository
interface ResourceDataRepository : CoroutineCrudRepository<Resource, Long> {
    fun findByResourceTypeCd(resourceType: String): Flow<Resource>

    fun findByPathLike(path: String): Flow<Resource>
}

@Repository
class ResourceRepositoryImpl(
    private val dslContext: DSLContext,
    private val databaseClient: DatabaseClient,
    private val resourceDataRepository: ResourceDataRepository
) : ResourceRepository {

    override fun findResourceAuthoritiesWithConditions(resourceTypeCd: String): Flow<Resource> {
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
                CSY_RESOURCE.RESOURCE_TYPE_CD.eq(DSL.param("resourceTypeCd", resourceTypeCd))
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
            .bind("resourceTypeCd", resourceTypeCd)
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
                    creater = row["creater"] as String,
                    createDtime = (row["create_dtime"] as OffsetDateTime).toZonedDateTime(),
                    updater = row["updater"] as String,
                    updateDtime = (row["update_dtime"] as OffsetDateTime).toZonedDateTime()
                )
            }
//            .all()
            .asFlow()
    }

    override suspend fun findById(resourceId: Long): Resource? = resourceDataRepository.findById(resourceId)

    override suspend fun existsById(resourceId: Long): Boolean = resourceDataRepository.existsById(resourceId)

    override fun findByResourceTypeCd(resourceTypeCd: String): Flow<Resource> = resourceDataRepository.findByResourceTypeCd(resourceTypeCd)

    override fun findByPathLike(path: String): Flow<Resource> = resourceDataRepository.findByPathLike(path)

    override suspend fun save(resource: Resource): Resource = resourceDataRepository.save(resource)
}
