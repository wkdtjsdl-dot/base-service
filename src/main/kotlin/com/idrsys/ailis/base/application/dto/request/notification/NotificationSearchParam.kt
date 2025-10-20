package com.idrsys.ailis.base.application.dto.request.notification

data class NotificationSearchParam (
    val readYn: Boolean? = null,
    val creator: String? = null,
    val startDate: String? = null,
    val endDate: String? = null
)
