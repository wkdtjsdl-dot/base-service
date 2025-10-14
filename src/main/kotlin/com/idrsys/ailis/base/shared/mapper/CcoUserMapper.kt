package com.idrsys.ailis.base.shared.mapper

import com.idrsys.ailis.base.application.dto.response.UserResponse
import com.idrsys.ailis.base.generated.jooq.tables.records.CcoUserRecord
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.ReportingPolicy

@Mapper(
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
interface CcoUserMapper {
    fun toResponse(entity: CcoUserRecord): UserResponse
}