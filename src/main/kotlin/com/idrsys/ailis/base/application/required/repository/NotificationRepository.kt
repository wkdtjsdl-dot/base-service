package com.idrsys.ailis.base.application.required.repository

import com.idrsys.ailis.base.application.dto.request.notification.NotificationSearchParam
import com.idrsys.ailis.base.domain.model.Notification
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.repository.kotlin.CoroutineCrudRepository

interface NotificationCustomRepository {

    suspend fun save(notification: Notification): Notification

    suspend fun findById(userNtcnId: Long): Notification?

    suspend fun findBySearchParam(param: NotificationSearchParam, pageable: Pageable, userId: String): Page<Notification>

    suspend fun countUnread(userId: String): Long

    suspend fun markAsRead(userNtcnId: Long, userId: String): Notification?

    suspend fun markAllAsRead(userId: String): Unit
}
