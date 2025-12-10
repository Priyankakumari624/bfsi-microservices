package com.example.bfsi.api_gateway.config;

import com.example.bfsi.api_gateway.filter.JwtAuthFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder, JwtAuthFilter jwtFilter) {
        return builder.routes()
                .route("auth_service", r -> r.path("/auth/**").uri("lb://AUTH-SERVICE"))
                .route("customer_service", r -> r.path("/customer/**").uri("lb://CUSTOMER-SERVICE"))
                .route("payment_service", r -> r.path("/payment/**")
                        .filters(f -> f.filter(jwtFilter))
                        .uri("lb://PAYMENT-SERVICE"))
                .build();
    }

}
