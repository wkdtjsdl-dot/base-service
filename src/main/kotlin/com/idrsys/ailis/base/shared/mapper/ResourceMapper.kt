package com.idrsys.ailis.base.shared.mapper

import com.idrsys.ailis.base.application.dto.request.ResourceCreateCommand
import com.idrsys.ailis.base.domain.model.Resource
import org.mapstruct.Mapper
import java.time.ZonedDateTime

@Mapper(componentModel = "spring")
interface ResourceMapper {
    fun toDomain(command: ResourceCreateCommand, creater: String, crDtime: ZonedDateTime): Resource
}
