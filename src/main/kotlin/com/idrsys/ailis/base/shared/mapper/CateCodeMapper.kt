package com.idrsys.ailis.base.shared.mapper

import com.idrsys.ailis.base.application.dto.response.CateCodeResponse
import com.idrsys.ailis.base.domain.model.CateCode
import org.mapstruct.Mapper

@Mapper(componentModel = "spring")
interface CateCodeMapper {
    fun toResponse(cateCode: CateCode): CateCodeResponse
}