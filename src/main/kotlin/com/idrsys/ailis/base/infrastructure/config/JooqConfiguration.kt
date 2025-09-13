package com.idrsys.ailis.base.infrastructure.config

import io.r2dbc.spi.ConnectionFactory
import org.jooq.DSLContext
import org.jooq.SQLDialect
import org.jooq.conf.RenderNameStyle
import org.jooq.conf.Settings
import org.jooq.impl.DSL
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary

@Configuration
class JooqConfiguration {

    @Bean("masterDslContext")
    fun masterDslContext(
        @Qualifier("masterConnectionFactory") masterConnectionFactory: ConnectionFactory
    ): DSLContext {
        return createDslContext()
    }

    @Bean("slaveDslContext")
    fun slaveDslContext(
        @Qualifier("slaveConnectionFactory") slaveConnectionFactory: ConnectionFactory
    ): DSLContext {
        return createDslContext()
    }

    @Bean
    @Primary
    fun dslContext(): DSLContext {
        return createDslContext()
    }

    private fun createDslContext(): DSLContext {
        val settings = Settings()
            .withRenderNameStyle(RenderNameStyle.LOWER)
            .withRenderSchema(true)
            .withRenderKeywordStyle(org.jooq.conf.RenderKeywordStyle.UPPER)

        return DSL.using(SQLDialect.POSTGRES, settings)
    }

    @Bean
    fun jooqSettings(): Settings {
        return Settings()
            .withRenderNameStyle(RenderNameStyle.LOWER)
            .withRenderSchema(true)
            .withRenderKeywordStyle(org.jooq.conf.RenderKeywordStyle.UPPER)
            .withExecuteLogging(true)
            .withLogSlowQueriesAfterSeconds(5)
    }
}

interface JooqRepository {
    fun masterContext(): DSLContext
    fun slaveContext(): DSLContext
}

abstract class BaseJooqRepository(
    @Qualifier("masterDslContext") private val masterDslContext: DSLContext,
    @Qualifier("slaveDslContext") private val slaveDslContext: DSLContext
) : JooqRepository {

    override fun masterContext(): DSLContext = masterDslContext
    override fun slaveContext(): DSLContext = slaveDslContext

    protected fun readOnlyContext(): DSLContext {
        // WebFlux 환경에서는 Reactor Context를 사용해야 하므로
        // 기본적으로 masterDslContext를 반환하고,
        // 명시적으로 read-only 작업이 필요한 경우 slaveDslContext를 직접 사용
        return masterDslContext
    }
}