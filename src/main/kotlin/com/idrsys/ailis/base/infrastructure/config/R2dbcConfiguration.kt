package com.idrsys.ailis.base.infrastructure.config

import io.r2dbc.pool.ConnectionPool
import io.r2dbc.pool.ConnectionPoolConfiguration
import io.r2dbc.spi.ConnectionFactories
import io.r2dbc.spi.ConnectionFactory
import io.r2dbc.spi.ConnectionFactoryOptions
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.data.r2dbc.config.AbstractR2dbcConfiguration
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.r2dbc.connection.R2dbcTransactionManager
import org.springframework.transaction.ReactiveTransactionManager
import org.springframework.transaction.annotation.EnableTransactionManagement

@Configuration
@EnableTransactionManagement
class R2dbcConfiguration(
    private val databaseProperties: DatabaseProperties,
    private val customDatabaseProperties: CustomDatabaseProperties
) : AbstractR2dbcConfiguration() {

    private fun getConnectionFactory(dsProperty: R2dbcConnectionProperties): ConnectionFactory =
        ConnectionFactoryOptions.builder()
            .from(ConnectionFactoryOptions.parse(dsProperty.url))
            .option(ConnectionFactoryOptions.USER, dsProperty.username)
            .option(ConnectionFactoryOptions.PASSWORD, dsProperty.password)
            .build()
            .run {
                val configuration = ConnectionPoolConfiguration.builder(ConnectionFactories.get(this))
                    .initialSize(dsProperty.pool.initialSize)
                    .maxSize(dsProperty.pool.maxSize)
                    .maxIdleTime(dsProperty.pool.maxIdleTime)
                    .validationQuery(dsProperty.pool.validationQuery)
                    .build();

                ConnectionPool(configuration)
            }

    @Bean("masterConnectionFactory")
    fun masterConnectionFactory(): ConnectionFactory = getConnectionFactory(databaseProperties.master)

    @Bean("slaveConnectionFactory")
    fun slaveConnectionFactory(): ConnectionFactory = getConnectionFactory(databaseProperties.slave)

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
