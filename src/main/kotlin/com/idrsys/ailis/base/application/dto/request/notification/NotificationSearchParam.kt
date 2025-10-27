package com.idrsys.ailis.base.application.dto.request.notification

import org.springframework.format.annotation.DateTimeFormat
import java.time.LocalDate

data class NotificationSearchParam(
    val q: String? = null,                  // 제목/내용 통합검색
    val notiTypeCd: String? = null,
    val putupYn: Boolean? = null,
    val popNotiYn: Boolean? = null,
    val useYn: Boolean? = true,

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    val startDate: LocalDate? = null,

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    val endDate: LocalDate? = null,
)
