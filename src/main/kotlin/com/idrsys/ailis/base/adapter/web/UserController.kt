package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.response.UserResponse
import com.idrsys.ailis.base.application.usecase.UserUseCase
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")
@Tag(name = "UserController", description = "사용자 Controller")
class UserController(
    private val userUseCase: UserUseCase
) {
    @GetMapping("/{userId}")
    @Operation(summary = "getUserById", description = "사용자 단건 조회")
    suspend fun getUserById(@PathVariable userId: String): UserResponse {
        return userUseCase.getUserById(userId)
    }
}
