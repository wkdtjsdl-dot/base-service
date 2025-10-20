package com.idrsys.ailis.base.shared.mapper

import com.idrsys.ailis.base.application.dto.response.NotificationResponse
import com.idrsys.ailis.base.domain.model.Notification
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.ReportingPolicy

@Mapper(
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
interface NotificationMapper {
    fun toResponse(notification: Notification): NotificationResponse
}
