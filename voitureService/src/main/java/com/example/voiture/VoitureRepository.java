package main.java.com.example.voiture;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository pour l'entité Voiture
 * 
 * JpaRepository fournit des méthodes CRUD par défaut:
 * - save(), findById(), findAll(), delete(), count(), etc.
 */
@Repository
public interface VoitureRepository extends JpaRepository<Voiture, Long> {
}

