package com.example.client;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository pour l'entité Client
 * 
 * JpaRepository fournit des méthodes CRUD par défaut:
 * - save(), findById(), findAll(), delete(), count(), etc.
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}

