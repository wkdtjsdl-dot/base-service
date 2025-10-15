package com.idrsys.ailis.base.application.dto.request.menu

import com.idrsys.reactive.enums.YNEnum

data class MenuSearchParam(
    val menuNm: String?,
    val useYn: YNEnum? = YNEnum.Y
)
