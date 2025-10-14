package com.idrsys.ailis.base.infrastructure.config

import io.r2dbc.spi.ConnectionFactory
import org.jooq.DSLContext
import org.jooq.SQLDialect
import org.jooq.conf.ParamType
import org.jooq.conf.Settings
import org.jooq.impl.DSL
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.r2dbc.connection.TransactionAwareConnectionFactoryProxy

@Configuration
class JooqConfiguration {

    @Bean
    @Primary
    fun dslContext(connectionFactory: ConnectionFactory): DSLContext {
        val txAware = TransactionAwareConnectionFactoryProxy(connectionFactory)

        val settings = Settings()
            .withRenderSchema(true)
            .withExecuteLogging(false)
            .withParamType(ParamType.NAMED)

        return DSL.using(txAware, SQLDialect.POSTGRES, settings)
    }
}
