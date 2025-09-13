package com.idrsys.ailis.base.infrastructure.config

import io.r2dbc.pool.ConnectionPool
import io.r2dbc.pool.ConnectionPoolConfiguration
import io.r2dbc.postgresql.PostgresqlConnectionConfiguration
import io.r2dbc.postgresql.PostgresqlConnectionFactory
import io.r2dbc.spi.ConnectionFactory
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.data.r2dbc.config.AbstractR2dbcConfiguration
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.r2dbc.connection.R2dbcTransactionManager
import org.springframework.transaction.ReactiveTransactionManager
import org.springframework.transaction.annotation.EnableTransactionManagement
import java.net.URI

@Configuration
@EnableTransactionManagement
class R2dbcConfiguration(
    private val databaseProperties: DatabaseProperties,
    private val customDatabaseProperties: CustomDatabaseProperties
) : AbstractR2dbcConfiguration() {

    @Bean("masterConnectionFactory")
    fun masterConnectionFactory(): ConnectionFactory {
        val masterConfig = databaseProperties.master
        val uri = URI.create(masterConfig.url.replace("r2dbc:postgresql://", "postgresql://"))
        
        val connectionConfiguration = PostgresqlConnectionConfiguration.builder()
            .host(uri.host)
            .port(uri.port)
            .database(uri.path.removePrefix("/").split("?")[0])
            .username(masterConfig.username)
            .password(masterConfig.password)
            .schema("base_scm")
            .build()

        val connectionFactory = PostgresqlConnectionFactory(connectionConfiguration)

        val poolConfiguration = ConnectionPoolConfiguration.builder(connectionFactory)
            .initialSize(masterConfig.pool.initialSize)
            .maxSize(masterConfig.pool.maxSize)
            .maxIdleTime(masterConfig.pool.maxIdleTime)
            .validationQuery(masterConfig.pool.validationQuery)
            .build()

        return ConnectionPool(poolConfiguration)
    }

    @Bean("slaveConnectionFactory")
    fun slaveConnectionFactory(): ConnectionFactory {
        val slaveConfig = databaseProperties.slave
        val uri = URI.create(slaveConfig.url.replace("r2dbc:postgresql://", "postgresql://"))
        
        val connectionConfiguration = PostgresqlConnectionConfiguration.builder()
            .host(uri.host)
            .port(uri.port)
            .database(uri.path.removePrefix("/").split("?")[0])
            .username(slaveConfig.username)
            .password(slaveConfig.password)
            .schema("base_scm")
            .build()

        val connectionFactory = PostgresqlConnectionFactory(connectionConfiguration)

        val poolConfiguration = ConnectionPoolConfiguration.builder(connectionFactory)
            .initialSize(slaveConfig.pool.initialSize)
            .maxSize(slaveConfig.pool.maxSize)
            .maxIdleTime(slaveConfig.pool.maxIdleTime)
            .validationQuery(slaveConfig.pool.validationQuery)
            .build()

        return ConnectionPool(poolConfiguration)
    }

    @Bean
    @Primary
    override fun connectionFactory(): ConnectionFactory {
        return if (customDatabaseProperties.readOnlyRouting) {
            val routingConnectionFactory = ReadWriteRoutingConnectionFactory()
            routingConnectionFactory.setTargetConnectionFactories(
                mapOf<String, ConnectionFactory>(
                    ReadWriteRoutingConnectionFactory.MASTER to masterConnectionFactory(),
                    ReadWriteRoutingConnectionFactory.SLAVE to slaveConnectionFactory()
                )
            )
            routingConnectionFactory.setDefaultTargetConnectionFactory(masterConnectionFactory())
            routingConnectionFactory
        } else {
            masterConnectionFactory()
        }
    }

    @Bean("masterR2dbcEntityTemplate")
    fun masterR2dbcEntityTemplate(
        @Qualifier("masterConnectionFactory") masterConnectionFactory: ConnectionFactory
    ): R2dbcEntityTemplate {
        return R2dbcEntityTemplate(masterConnectionFactory)
    }

    @Bean("slaveR2dbcEntityTemplate")
    fun slaveR2dbcEntityTemplate(
        @Qualifier("slaveConnectionFactory") slaveConnectionFactory: ConnectionFactory
    ): R2dbcEntityTemplate {
        return R2dbcEntityTemplate(slaveConnectionFactory)
    }

    @Bean
    fun reactiveTransactionManager(): ReactiveTransactionManager {
        return R2dbcTransactionManager(connectionFactory())
    }
}