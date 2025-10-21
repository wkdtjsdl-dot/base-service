package com.idrsys.ailis.base.shared.mapper

import com.idrsys.ailis.base.application.dto.response.BzStndCodeResponse
import com.idrsys.ailis.base.domain.model.BzStndCode
import org.mapstruct.Mapper

@Mapper(componentModel = "spring")
interface BzStndCodeMapper {

    fun toResponse(bzStndCode: BzStndCode): BzStndCodeResponse

}