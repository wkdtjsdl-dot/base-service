package com.idrsys.ailis.base.application.required.repository

import com.idrsys.ailis.base.application.dto.request.menu.MenuSearchParam
import com.idrsys.ailis.base.domain.model.Menu
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Sort

interface MenuCustomRepository {

    suspend fun save(menu: Menu): Menu

    fun findForTree(param: MenuSearchParam, sort: Sort): Flow<Menu>
    suspend fun findById(menuId: Long): Menu?
    fun findByIdWithDetails(menuId: Long): Flow<Map<String, Any>>

    fun findBy(param: MenuSearchParam, sort: Sort): Flow<Menu>


}
