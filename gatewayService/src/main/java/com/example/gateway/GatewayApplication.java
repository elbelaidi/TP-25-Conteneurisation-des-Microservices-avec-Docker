package main.java.com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Application principale du Gateway Service
 * 
 * Cette application Spring Cloud Gateway est configuree pour:
 * - Servir de point entree unique pour tous les microservices
 * - Routage dynamique vers les services enregistres dans Consul
 * - Load balancing entre les instances de services
 * 
 * L'API Gateway permet de:
 * - Unifier l'acces aux differents microservices
 * - Centraliser la securite (authentification, autorisation)
 * - Implementer des politiques de rate limiting
 * - Monitoring et logging centralise
 * 
 * @EnableDiscoveryClient Active la decouverte automatique des services via Consul
 */
@SpringBootApplication
@EnableDiscoveryClient
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}

