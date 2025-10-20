package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.notification.NotificationRegisterCommand
import com.idrsys.ailis.base.application.dto.request.notification.NotificationSearchParam
import com.idrsys.ailis.base.application.dto.response.NotificationResponse
import com.idrsys.ailis.base.application.required.repository.NotificationCustomRepository
import com.idrsys.ailis.base.application.usecase.NotificationUseCase
import com.idrsys.ailis.base.domain.model.Notification
import com.idrsys.ailis.base.shared.exception.NotFoundException
import com.idrsys.ailis.base.shared.mapper.NotificationMapper
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class NotificationService(
    private val notificationRepository: NotificationCustomRepository,
    private val notificationMapper: NotificationMapper
) : NotificationUseCase {
    override suspend fun searchNotifications(searchParam: NotificationSearchParam, pageable: Pageable, userId: String): Page<NotificationResponse> {
        return notificationRepository.findBySearchParam(searchParam, pageable, userId).map { notification ->
            notificationMapper.toResponse(notification)
        }
    }

    override suspend fun registerNotification(command: NotificationRegisterCommand, creator: String): NotificationResponse {
        val now = LocalDateTime.now()

        val newNotification = Notification(
            userNtcnId = 0L,
            userId = command.userId,
            ntcnType = command.ntcnType,
            ntcnTitle = command.ntcnTitle,
            ntcnCont = command.ntcnCont,
            ntcnLink = command.ntcnLink,
            readYn = false,
            creator = creator,
            createDtime = now,
            updater = creator,
            updateDtime = now,
            useYn = command.useYn
        ).apply { setAsNew() }

        val notification = notificationRepository.save(newNotification)

        return notificationMapper.toResponse(notification)
    }

    override suspend fun markAsRead(userNtcnId: Long, userId: String): NotificationResponse {
        val notification = notificationRepository.markAsRead(userNtcnId, userId) ?: throw NotFoundException(userNtcnId.toString())
        return notificationMapper.toResponse(notification)
    }

    override suspend fun getUnreadCount(userId: String): Long {
        return notificationRepository.countUnread(userId)
    }

    override suspend fun markAllAsRead(userId: String): Unit {
        return notificationRepository.markAllAsRead(userId)
    }
}
