package com.example.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Application principale du Service Client
 * 
 * Cette application Spring Boot est configuree pour:
 * - S'enregistrer automatiquement aupres de Consul
 * - Se connecter a MySQL pour persister les donnees
 * - Exposer des endpoints REST pour la gestion des clients
 * 
 * @EnableDiscoveryClient Active l'enregistrement du service dans Consul
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);
    }
}

