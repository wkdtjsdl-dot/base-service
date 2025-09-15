package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.domain.model.Resource
import com.idrsys.ailis.base.domain.repository.ResourceCustomRepository
import com.idrsys.ailis.base.domain.vo.AuditVo
import com.idrsys.ailis.base.generated.jooq.tables.CsyResource.CSY_RESOURCE
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import org.jooq.DSLContext
import org.springframework.data.repository.Repository

@org.springframework.stereotype.Repository
interface ResourceRepository : Repository<Resource, Long>, ResourceCustomRepository {
    suspend fun save(resource: Resource): Resource

    suspend fun findById(resourceId: Long): Resource?
}

class ResourceRepositoryImpl(
    private val dslContext: DSLContext,
) : ResourceCustomRepository {

    override fun findResourceAuthoritiesWithConditions(resourceType: String): Flow<Resource> {
        return dslContext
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
                CSY_RESOURCE.RESOURCE_TYPE_CD.eq(resourceType)
                    .and(CSY_RESOURCE.DEL_YN.eq("N"))
            )
            .orderBy(
                CSY_RESOURCE.DEPTH.desc(),
                CSY_RESOURCE.PATH.desc(),
                CSY_RESOURCE.METHOD.asc()
            )
            .fetch()
            .map { record ->
                Resource(
                    resourceId = record[CSY_RESOURCE.RESOURCE_ID],
                    resourceNm = record[CSY_RESOURCE.RESOURCE_NM]!!,
                    resourceTypeCd = record[CSY_RESOURCE.RESOURCE_TYPE_CD]!!,
                    path = record[CSY_RESOURCE.PATH]!!,
                    depth = record[CSY_RESOURCE.DEPTH]!!,
                    selector = record[CSY_RESOURCE.SELECTOR],
                    method = record[CSY_RESOURCE.METHOD],
                    authCd = record[CSY_RESOURCE.AUTH_CD]!!,
                    useYn = record[CSY_RESOURCE.USE_YN]!!.first(),
                    delYn = record[CSY_RESOURCE.DEL_YN]!!.first(),
                    auditInfo = AuditVo(
                        creater = record[CSY_RESOURCE.CREATER]!!,
                        createDtime = record[CSY_RESOURCE.CREATE_DTIME]!!.toLocalDateTime(),
                        updater = record[CSY_RESOURCE.UPDATER]!!,
                        updateDtime = record[CSY_RESOURCE.UPDATE_DTIME]!!.toLocalDateTime()
                    )
                )
            }
            .asFlow()
    }
}
