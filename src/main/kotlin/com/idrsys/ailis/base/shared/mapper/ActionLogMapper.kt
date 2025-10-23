package com.idrsys.ailis.base.shared.mapper

import com.idrsys.ailis.base.application.dto.response.actionlog.ActionLogResponse
import com.idrsys.ailis.base.domain.model.ActionLog
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.ReportingPolicy

@Mapper(
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
interface ActionLogMapper {
    @Mapping(source = "actionLogId", target = "actionLogId")
    @Mapping(source = "creator", target = "userId") // ActionLog의 creator를 userId로 매핑
    fun toResponse(actionLog: ActionLog): ActionLogResponse
}
