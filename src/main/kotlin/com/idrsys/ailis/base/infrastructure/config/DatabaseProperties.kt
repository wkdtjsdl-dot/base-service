package com.idrsys.ailis.base.infrastructure.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.stereotype.Component
import java.time.Duration

@Component
@EnableConfigurationProperties
@ConfigurationProperties(prefix = "spring.r2dbc")
data class DatabaseProperties(
    var master: R2dbcConnectionProperties = R2dbcConnectionProperties(),
    var slave: R2dbcConnectionProperties = R2dbcConnectionProperties()
)

data class R2dbcConnectionProperties(
    var url: String = "",
    var username: String = "",
    var password: String = "",
    var pool: PoolProperties = PoolProperties()
)

data class PoolProperties(
    var initialSize: Int = 5,
    var maxSize: Int = 20,
    var maxIdleTime: Duration = Duration.ofMinutes(30),
    var validationQuery: String = "SELECT 1"
)

@Component
@EnableConfigurationProperties
@ConfigurationProperties(prefix = "database")
data class CustomDatabaseProperties(
    var master: DatabaseConfig = DatabaseConfig(),
    var slave: DatabaseConfig = DatabaseConfig(),
    var readOnlyRouting: Boolean = true
)

data class DatabaseConfig(
    var enabled: Boolean = true
)