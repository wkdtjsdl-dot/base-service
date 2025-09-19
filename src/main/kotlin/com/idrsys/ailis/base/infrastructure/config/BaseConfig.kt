package com.idrsys.ailis.base.infrastructure.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.factory.PasswordEncoderFactories
import org.springframework.security.crypto.password.DelegatingPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder

@Configuration
class BaseConfig {
    @Bean
    fun passwordEncoder(): PasswordEncoder {
        val encodingId = "bcrypt"
        val encoders = mapOf(
            encodingId to BCryptPasswordEncoder()
        )

        return DelegatingPasswordEncoder(encodingId, encoders)
    }
}
