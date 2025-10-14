package com.idrsys.ailis.base.application.dto.request.menu

import com.idrsys.reactive.enums.YNEnum

data class MenuRegisterCommand(
    val menuNm: String,
    val siteCd: String?,
    val upMenuId: Long?,
    val menuDesc: String?,
    val depth: Int,
    val sortOrder: Int,
    val menuType: String,
    val menuIcon: String?,
    val resourceId: Long?
)

data class MenuUpdateCommand(
    val menuNm: String,
    val siteCd: String?,
    val upMenuId: Long?,
    val menuDesc: String?,
    val depth: Int,
    val sortOrder: Int,
    val menuType: String,
    val menuIcon: String?,
    val resourceId: Long?,
    val useYn: YNEnum
)
