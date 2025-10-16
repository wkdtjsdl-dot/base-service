package com.idrsys.ailis.base.shared.mapper

import com.idrsys.ailis.base.application.dto.response.SysCodeResponse
import com.idrsys.ailis.base.domain.model.SysCode
import org.mapstruct.Mapper

@Mapper(componentModel = "spring")
interface SystemCodeMapper {
    fun toResponse(sysCode: SysCode): SysCodeResponse
}