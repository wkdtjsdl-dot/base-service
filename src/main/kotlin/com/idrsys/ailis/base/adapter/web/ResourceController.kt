package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.AuthenticationAdmin
import com.idrsys.web.annotation.JwtAuthorization
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/resources")
class ResourceController {
    @GetMapping
    fun getResource(@JwtAuthorization auth: AuthenticationAdmin): List<String> {
        return listOf()
    }
}
