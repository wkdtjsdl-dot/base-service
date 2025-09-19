package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.AuthenticationAdmin
import com.idrsys.ailis.base.application.dto.request.UserRegisterCommand
import com.idrsys.ailis.base.application.dto.request.UserSearchCommand
import com.idrsys.ailis.base.application.usecase.UserUseCase
import com.idrsys.ailis.base.domain.model.User
import com.idrsys.web.annotation.JwtAuthorization
import com.idrsys.web.annotation.SearchDtoParam
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.enums.ParameterIn
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.tags.Tag
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/users")
@Tag(name = "UserController", description = "사용자 Controller")
class UserController(
    private val userUseCase: UserUseCase
) {
    
    @GetMapping
    @Operation(summary = "userPage", description = "사용자 목록 조회")
    @Parameter(name = "q", description = "사용자 목록 조회 조건", `in` = ParameterIn.QUERY, schema = Schema(type = "string"))
    @Parameter(name = "page", description = "페이지번호(0부터 시작)", `in` = ParameterIn.QUERY, schema = Schema(type = "integer"))
    @Parameter(name = "size", description = "페이징 사이즈", `in` = ParameterIn.QUERY, schema = Schema(type = "integer"))
    @Parameter(name = "sort", description = "정렬 (예: userNm,asc)", `in` = ParameterIn.QUERY, schema = Schema(type = "string"))
    suspend fun getUserList(
        @SearchDtoParam @Parameter(hidden = true) command: UserSearchCommand,
        @RequestParam(defaultValue = "0") @Parameter(hidden = true) page: Int,
        @RequestParam(defaultValue = "10") @Parameter(hidden = true) size: Int,
        @RequestParam(required = false) @Parameter(hidden = true) sort: String?
    ): Flow<User> {
        val pageable = createPageable(page, size, sort)
        return userUseCase.getUserList(command, pageable)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "registerUser", description = "사용자 등록")
    suspend fun registerUser(
        @RequestBody command: UserRegisterCommand, @JwtAuthorization auth: AuthenticationAdmin
    ): User {
        return userUseCase.registerUser(command, auth.adminId)
    }

    private fun createPageable(page: Int, size: Int, sort: String?): Pageable {
        return if (sort != null) {
            val sortParts = sort.split(",")
            val property = sortParts[0]
            val direction = if (sortParts.size > 1 && sortParts[1].lowercase() == "desc") {
                Sort.Direction.DESC
            } else {
                Sort.Direction.ASC
            }
            PageRequest.of(page, size, Sort.by(direction, property))
        } else {
            PageRequest.of(page, size)
        }
    }
}