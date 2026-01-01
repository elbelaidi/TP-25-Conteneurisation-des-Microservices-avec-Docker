package main.java.com.example.gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration de l'API Gateway
 * 
 * Definit les routes vers les microservices:
 * - /client/** -> service-client
 * - /voiture/** -> service-voiture
 * 
 * Ces routes utilisent la decouverte de services via Consul,
 * donc pas besoin de specify des URLs fixes.
 */
@Configuration
public class GatewayConfig {

    /**
     * Configure les routes du Gateway
     * 
     * Route vers le service Client:
     * - Les requetes /client/** sont forwarding vers service-client
     * 
     * Route vers le service Voiture:
     * - Les requetes /voiture/** sont forwarding vers service-voiture
     */
    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Route vers le service Client
                .route("client-service", r -> r
                        .path("/client/**")
                        .uri("lb://service-client"))
                
                // Route vers le service Voiture
                .route("voiture-service", r -> r
                        .path("/voiture/**")
                        .uri("lb://service-voiture"))
                
                // Route par defaut pour les autres requetes
                .route("default-route", r -> r
                        .path("/")
                        .uri("http://localhost:8888"))
                
                .build();
    }
}

