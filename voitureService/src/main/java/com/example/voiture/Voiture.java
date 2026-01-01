package com.example.voiture;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité Voiture - Représente un véhicule dans la base de données
 * 
 * Cette classe est mappée à la table Micro_VoitureDB via JPA/Hibernate.
 * Lombok est utilisé pour générer automatiquement les getters/setters.
 */
@Entity
@Table(name = "voitures")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voiture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marque;
    private String modele;
    private Integer annee;
    private String couleur;
    private String immatriculation;
    private Boolean disponible;
}

