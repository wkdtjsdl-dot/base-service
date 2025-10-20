package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.notification.NotificationRegisterCommand
import com.idrsys.ailis.base.application.dto.request.notification.NotificationSearchParam
import com.idrsys.ailis.base.application.dto.response.NotificationResponse
import com.idrsys.ailis.base.application.usecase.NotificationUseCase
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import com.idrsys.web.annotation.JwtAuthorization
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag
import org.springdoc.core.annotations.ParameterObject
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.web.PageableDefault
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users/ntcn")
@Tag(name = "NotificationController", description = "알림 Controller")
class NotificationController(
    private val notificationUseCase: NotificationUseCase
) {
    @GetMapping
    @Operation(summary = "notification Page", description = "알림 목록 조회")
    suspend fun getNotificationList(
        @ParameterObject param: NotificationSearchParam,
        @PageableDefault(page = 0, size = 15) pageable: Pageable,
        @JwtAuthorization auth: AuthenticationAdmin // Add auth parameter
    ): Page<NotificationResponse> {
        return notificationUseCase.searchNotifications(param, pageable, auth.adminId)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "registerNotification", description = "알림 등록")
    suspend fun registerNotification(
        @RequestBody command: NotificationRegisterCommand, @JwtAuthorization auth: AuthenticationAdmin
    ): NotificationResponse {
        return notificationUseCase.registerNotification(command, auth.adminId)
    }

    @PutMapping("/{userNtcnId}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "markAsRead", description = "알림 읽음 처리")
    suspend fun markAsRead(
        @PathVariable userNtcnId: Long,
        @JwtAuthorization auth: AuthenticationAdmin
    ): NotificationResponse {
        return notificationUseCase.markAsRead(userNtcnId, auth.adminId)
    }

    @PutMapping // New endpoint for marking all as read
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "markAllAsRead", description = "모든 알림 읽음 처리")
    suspend fun markAllAsRead(
        @JwtAuthorization auth: AuthenticationAdmin
    ): Unit {
        return notificationUseCase.markAllAsRead(auth.adminId)
    }

    @GetMapping("/unread-count")
    @Operation(summary = "getUnreadCount", description = "읽지 않은 알림 수 조회")
    suspend fun getUnreadCount(
        @JwtAuthorization auth: AuthenticationAdmin
    ): Long {
        return notificationUseCase.getUnreadCount(auth.adminId)
    }
}
