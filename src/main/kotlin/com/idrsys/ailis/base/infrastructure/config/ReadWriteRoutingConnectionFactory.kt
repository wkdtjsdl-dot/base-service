package com.idrsys.ailis.base.infrastructure.config

import io.r2dbc.spi.Connection
import io.r2dbc.spi.ConnectionFactory
import io.r2dbc.spi.ConnectionFactoryMetadata
import org.reactivestreams.Publisher
import org.springframework.transaction.reactive.TransactionSynchronizationManager
import reactor.core.publisher.Mono
import reactor.util.context.Context

class ReadWriteRoutingConnectionFactory(
    private val masterConnectionFactory: ConnectionFactory,
    private val slaveConnectionFactory: ConnectionFactory
) : ConnectionFactory {

    companion object {
        const val READ_ONLY_CONTEXT_KEY = "database.readOnly"
    }

    override fun create(): Publisher<out Connection> {
        return determineCurrentConnectionFactory()
            .flatMap { connectionFactory ->
                Mono.from(connectionFactory.create())
            }
    }

    override fun getMetadata(): ConnectionFactoryMetadata {
        return masterConnectionFactory.metadata
    }

    private fun determineCurrentConnectionFactory(): Mono<ConnectionFactory> {
        return TransactionSynchronizationManager.forCurrentTransaction()
            .flatMap { transactionSynchronizationManager ->
                val isReadOnly = transactionSynchronizationManager
                    .isCurrentTransactionReadOnly()
                
                if (isReadOnly) {
                    Mono.just(slaveConnectionFactory)
                } else {
                    Mono.just(masterConnectionFactory)
                }
            }
            .switchIfEmpty(
                // No transaction context, check Reactor Context
                Mono.deferContextual { contextView ->
                    val isReadOnly = contextView.getOrDefault(READ_ONLY_CONTEXT_KEY, false) as Boolean
                    if (isReadOnly) {
                        Mono.just(slaveConnectionFactory)
                    } else {
                        Mono.just(masterConnectionFactory)
                    }
                }
            )
    }
}

object ReactiveContextUtils {
    const val READ_ONLY_CONTEXT_KEY = "database.readOnly"

    fun withReadOnlyContext(): Context {
        return Context.of(READ_ONLY_CONTEXT_KEY, true)
    }

    fun isReadOnlyFromContext(context: Context): Boolean {
        return context.getOrDefault(READ_ONLY_CONTEXT_KEY, false) as Boolean
    }
}

annotation class ReadOnlyDataSource

class ReadOnlyConnectionFactoryWrapper(
    private val delegate: ConnectionFactory
) : ConnectionFactory {

    override fun create(): Publisher<out Connection> {
        return Mono.from(delegate.create())
            .contextWrite { context ->
                context.put(ReactiveContextUtils.READ_ONLY_CONTEXT_KEY, true)
            }
    }

    override fun getMetadata(): ConnectionFactoryMetadata {
        return delegate.metadata
    }
}