package com.gestion.cursos.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Rutas para Microservicio de Cursos
                .route("cursos-service", r -> r
                        .path("/api/cursos/**")
                        .uri("http://localhost:8081"))

                // Rutas para Microservicio de Inscripciones
                .route("inscripciones-service", r -> r
                        .path("/api/inscripciones/**")
                        .uri("http://localhost:8082"))

                .build();
    }
}