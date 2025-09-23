package com.idrsys.ailis.base.infrastructure.config

import com.idrsys.reactive.resolver.JwtAuthorizationArgumentResolver
import com.idrsys.reactive.resolver.SearchArgumentResolver
import com.idrsys.web.jwt.JwtProvider
import com.idrsys.web.jwt.JwtTokenProvider
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication.Type
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.reactive.config.WebFluxConfigurer
import org.springframework.web.reactive.result.method.annotation.ArgumentResolverConfigurer

@Configuration
@ConditionalOnWebApplication(type = Type.REACTIVE)
class ResolverConfiguration() : WebFluxConfigurer {
    @Value("\${jwt.secretkey}")
    private val jwtSecretKey: String =""

    @Bean
    fun jwtProvider(): JwtProvider = JwtTokenProvider(jwtSecretKey)

    override fun configureArgumentResolvers(configurer: ArgumentResolverConfigurer) {
        configurer.addCustomResolver(JwtAuthorizationArgumentResolver(jwtProvider()))
        configurer.addCustomResolver(SearchArgumentResolver())
    }
}
