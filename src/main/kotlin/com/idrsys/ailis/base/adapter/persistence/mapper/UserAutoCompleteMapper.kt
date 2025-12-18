package com.idrsys.ailis.base.adapter.persistence.mapper

import com.idrsys.ailis.base.application.dto.query.CreatorAutoCompleteInfo
import io.r2dbc.spi.Row

internal fun Row.toCreatorAutoCompleteInfo(): CreatorAutoCompleteInfo {
    return CreatorAutoCompleteInfo(
        userId = this.get("user_id", String::class.java)!!,
        userNm = this.get("user_nm", String::class.java)!!
    )
}
