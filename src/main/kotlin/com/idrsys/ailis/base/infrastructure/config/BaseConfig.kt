package com.idrsys.ailis.base.infrastructure.config

import com.idrsys.ailis.base.domain.model.User
import org.apache.poi.ss.formula.functions.T
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.r2dbc.mapping.event.BeforeConvertCallback
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.DelegatingPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import reactor.core.publisher.Mono
import java.util.*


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

    @Bean
    fun beforeConvertCallback(): BeforeConvertCallback<User> {
        return BeforeConvertCallback { entity: User, _: org.springframework.data.relational.core.sql.SqlIdentifier? ->
            if (entity.userId == null) {
                // 예: UUID, Snowflake, 커스텀 생성 로직
                Mono.just<User>(
//                    entity.withId(
//                        UUID.randomUUID().toString()
//                    )
                    entity
                )
            } else Mono.just<User>(entity)
        }
    }
}
