package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.menu.MenuRegisterCommand
import com.idrsys.ailis.base.application.dto.request.menu.MenuSearchParam
import com.idrsys.ailis.base.application.dto.request.menu.MenuUpdateCommand
import com.idrsys.ailis.base.application.dto.response.MenuDetailResponse
import com.idrsys.ailis.base.application.dto.response.MenuListResponse
import com.idrsys.ailis.base.application.dto.response.MenuTreeResponse
import com.idrsys.ailis.base.domain.model.Menu
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.Sort

interface MenuUseCase {
    suspend fun findAllAsTree(param: MenuSearchParam, sort: Sort): List<MenuTreeResponse>
    fun searchMenus(param: MenuSearchParam, sort: Sort): Flow<MenuListResponse>
    suspend fun findMenuById(menuId: Long): MenuDetailResponse
    suspend fun registerMenu(command: MenuRegisterCommand, creator: String): Menu
    suspend fun updateMenu(menuId: Long, command: MenuUpdateCommand, updater: String): Menu
    suspend fun deleteMenu(menuId: Long, updater: String)
}
