package com.idrsys.ailis.base.adapter.web

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/resources")
class ResourceController {
    @GetMapping
    fun getResource(): List<String> {
        return listOf()
    }
}
