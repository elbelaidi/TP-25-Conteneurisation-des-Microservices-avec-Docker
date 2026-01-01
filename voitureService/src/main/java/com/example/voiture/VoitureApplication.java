package com.example.voiture;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Application principale du Service Voiture
 * 
 * Cette application Spring Boot est configurée pour:
 * - S'enregistrer automatiquement auprès de Consul
 * - Se connecter à MySQL pour persister les données
 * - Exposer des endpoints REST pour la gestion des véhicules
 * 
 * @EnableDiscoveryClient Active l'enregistrement du service dans Consul
 */
@SpringBootApplication
@EnableDiscoveryClient
public class VoitureApplication {

    public static void main(String[] args) {
        SpringApplication.run(VoitureApplication.class, args);
    }
}

