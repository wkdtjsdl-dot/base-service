package com.idrsys.ailis.base.application.dto.response

import org.springframework.data.domain.Page

data class UserListResponse(
    val users: List<UserResponse>,
    val totalElements: Long,
    val totalPages: Int,
    val number: Int,
    val size: Int,
    val hasNext: Boolean,
    val hasPrevious: Boolean
) {
    companion object {
        fun from(page: Page<UserResponse>): UserListResponse {
            return UserListResponse(
                users = page.content,
                totalElements = page.totalElements,
                totalPages = page.totalPages,
                number = page.number,
                size = page.size,
                hasNext = page.hasNext(),
                hasPrevious = page.hasPrevious()
            )
        }
    }
}