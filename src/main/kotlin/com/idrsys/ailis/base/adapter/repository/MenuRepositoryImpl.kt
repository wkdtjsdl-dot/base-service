package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.application.dto.request.menu.MenuSearchParam
import com.idrsys.ailis.base.application.required.repository.MenuCustomRepository
import com.idrsys.ailis.base.domain.model.Menu
import com.idrsys.ailis.base.generated.jooq.tables.CsyMenu.CSY_MENU
import com.idrsys.ailis.base.generated.jooq.tables.CsyResource.CSY_RESOURCE
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import org.jooq.Condition
import org.jooq.DSLContext
import org.jooq.SortField
import org.jooq.impl.DSL
import org.springframework.data.domain.Sort
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository
import java.time.LocalDateTime


@Repository
interface MenuDataRepository : CoroutineCrudRepository<Menu, Long>

@Repository
class MenuRepositoryImpl(
    private val menuDataRepository: MenuDataRepository,
    private val dslContext: DSLContext,
    private val databaseClient: DatabaseClient
) : MenuCustomRepository {

    override fun findBy(param: MenuSearchParam, sort: Sort): Flow<Menu> {
        val conditions = mutableListOf<Condition>()
        param.menuNm?.let { conditions.add(CSY_MENU.MENU_NM.likeIgnoreCase("%${it.trim()}%")) }
        param.useYn?.let { conditions.add(CSY_MENU.USE_YN.eq(it)) }

        val query = dslContext.selectFrom(CSY_MENU)
            .where(conditions)
            .orderBy(sort.toSortFields())

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement.fetch()
            .all()
            .map { row -> toMenu(row) }
            .asFlow()
    }

    override fun findForTree(param: MenuSearchParam, sort: Sort): Flow<Menu> {
        val isSearchParamEmpty = param.menuNm.isNullOrBlank() && param.useYn == null

        val query = if (isSearchParamEmpty) {
            dslContext.selectFrom(CSY_MENU)
                .orderBy(sort.toSortFields())
        } else {
            val treePath = DSL.name("tree_path")
            val d = CSY_MENU.`as`("d")
            val tp = CSY_MENU.`as`(treePath)

            val conditions = mutableListOf<Condition>()
            param.menuNm?.let { conditions.add(CSY_MENU.MENU_NM.likeIgnoreCase("%${it.trim()}%")) }
            param.useYn?.let { conditions.add(CSY_MENU.USE_YN.eq(it)) }

            val anchor = dslContext.select(*CSY_MENU.fields())
                .from(CSY_MENU)
                .where(conditions)

            val ancestors = dslContext.select(*d.fields())
                .from(d)
                .join(tp).on(d.MENU_ID.eq(tp.UP_MENU_ID))

            val descendants = dslContext.select(*d.fields())
                .from(d)
                .join(tp).on(d.UP_MENU_ID.eq(tp.MENU_ID))

            dslContext.withRecursive(treePath).`as`(
                anchor.unionAll(ancestors).unionAll(descendants)
            )
                .selectDistinct()
                .from(treePath)
                .orderBy(sort.toSortFields())
        }

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }

        return statement.fetch()
            .all()
            .map { row -> toMenu(row) }
            .asFlow()
    }

    override fun findByIdWithDetails(menuId: Long): Flow<Map<String, Any>> {
        val query = dslContext.select(CSY_MENU.asterisk(), CSY_RESOURCE.PATH, CSY_RESOURCE.AUTH_CD)
            .from(CSY_MENU)
            .leftJoin(CSY_RESOURCE).on(CSY_MENU.RESOURCE_ID.eq(CSY_RESOURCE.RESOURCE_ID))
            .where(CSY_MENU.MENU_ID.eq(menuId))

        var statement = databaseClient.sql(query.sql)
        query.bindValues.forEachIndexed { index, value ->
            statement = statement.bind(index, value!!)
        }
        return statement.fetch().all().asFlow()
    }

    private fun toMenu(row: Map<String, Any>): Menu {
        return Menu(
            menuId = (row["menu_id"] as Number).toLong(),
            menuNm = row["menu_nm"] as String,
            siteCd = row["site_cd"] as String?,
            upMenuId = (row["up_menu_id"] as Number?)?.toLong(),
            menuDesc = row["menu_desc"] as String?,
            depth = row["depth"] as Int,
            sortOrder = row["sort_order"] as Int,
            menuType = row["menu_type"] as String,
            menuIcon = row["menu_icon"] as String?,
            resourceId = (row["resource_id"] as Number?)?.toLong(),
            useYn = row["use_yn"] as Boolean,
            creator = row["creator"] as String,
            createDtime = row["create_dtime"] as LocalDateTime,
            updater = row["updater"] as String,
            updateDtime = row["update_dtime"] as LocalDateTime
        )
    }

    private fun Sort.toSortFields(): List<SortField<*>> {
        return this.map { order ->
            val fieldName = when (order.property) {
                "depth" -> CSY_MENU.DEPTH.name
                "sortOrder" -> CSY_MENU.SORT_ORDER.name
                "menuNm" -> CSY_MENU.MENU_NM.name
                else -> order.property
            }
            val field = DSL.field(DSL.name(fieldName))
            if (field != null) {
                if (order.isAscending) field.asc() else field.desc()
            } else {
                null
            }
        }.filterNotNull().toList()
    }

    override suspend fun save(menu: Menu): Menu {
        return menuDataRepository.save(menu)
    }

    override suspend fun findById(menuId: Long): Menu? {
        return menuDataRepository.findById(menuId)
    }
}