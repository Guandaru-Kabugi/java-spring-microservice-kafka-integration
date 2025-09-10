package com.learning2.gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder){
        return builder.routes()
                .route("accounts", r -> r.path("/api/v1/customers/**")
                        .filters(f -> f.circuitBreaker(config -> config.setName("accountsCircuitBreaker").setFallbackUri("forward:/fallback/customer")))
                                .uri("lb://ACCOUNTS"))
                .route("loans", r -> r.path("/api/v1/loans/**")
                        .filters(f -> f.circuitBreaker(config -> config.setName("customerService").setFallbackUri("forward:/fallback/loan")))
                        .uri("lb://LOANS"))
                .build();
    }
}
