package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.notification.NotificationRegisterCommand
import com.idrsys.ailis.base.application.dto.request.notification.NotificationSearchParam
import com.idrsys.ailis.base.application.dto.response.NotificationResponse
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable

interface NotificationUseCase {
    suspend fun searchNotifications(searchParam: NotificationSearchParam, pageable: Pageable, userId: String): Page<NotificationResponse>

    suspend fun registerNotification(command: NotificationRegisterCommand, creator: String): NotificationResponse

    suspend fun markAsRead(userNtcnId: Long, userId: String): NotificationResponse

    suspend fun getUnreadCount(userId: String): Long

    suspend fun markAllAsRead(userId: String): Long
}
