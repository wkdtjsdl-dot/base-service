package com.idrsys.ailis.base.infrastructure.config

import com.idrsys.ailis.base.domain.model.User
import com.idrsys.common.kor2dbc.config.EnableCommOnMstSlvR2dbcDataSourceConfiguration
import com.idrsys.common.kor2dbc.datasource.CustomDatabaseProperties
import com.idrsys.common.kor2dbc.datasource.DatabaseProperties
import com.idrsys.common.kor2dbc.generator.UuidIdGeneratorCallback
import org.apache.poi.ss.formula.functions.T
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.r2dbc.mapping.event.BeforeConvertCallback
import org.springframework.data.r2dbc.mapping.event.BeforeSaveCallback
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.DelegatingPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import reactor.core.publisher.Mono
import java.util.*


@Configuration
@EnableCommOnMstSlvR2dbcDataSourceConfiguration
@EnableR2dbcRepositories(
    basePackages = ["com.idrsys.ailis.base.adapter.repository"],
    entityOperationsRef = "r2dbcEntityTemplate"
)
class BaseConfig {

    @Bean
    @ConfigurationProperties(prefix = "spring.r2dbc")
    fun databaseProperties(): DatabaseProperties = DatabaseProperties()

    @Bean
    @ConfigurationProperties(prefix = "database")
    fun customDatabaseProperties(): CustomDatabaseProperties = CustomDatabaseProperties()

    @Bean
    fun passwordEncoder(): PasswordEncoder {
        val encodingId = "bcrypt"
        val encoders = mapOf(
            encodingId to BCryptPasswordEncoder()
        )

        return DelegatingPasswordEncoder(encodingId, encoders)
    }

//    @Bean
//    fun beforeConvertCallback(): BeforeConvertCallback<User> {
//        return BeforeConvertCallback { entity: User, _: org.springframework.data.relational.core.sql.SqlIdentifier? ->
//            if (entity.userId == null) {
//                // 예: UUID, Snowflake, 커스텀 생성 로직
//                Mono.just<User>(
////                    entity.withId(
////                        UUID.randomUUID().toString()
////                    )
//                    entity
//                )
//            } else Mono.just<User>(entity)
//        }
//    }

    @Bean
    fun beforeSaveCallback(): BeforeSaveCallback<T> = UuidIdGeneratorCallback()
}
