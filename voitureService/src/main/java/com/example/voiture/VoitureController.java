package main.java.com.example.voiture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller pour le Service Voiture
 * 
 * Expose les endpoints CRUD pour la gestion des véhicules:
 * - GET /api/voitures - Liste toutes les voitures
 * - GET /api/voitures/{id} - Récupère une voiture par son ID
 * - POST /api/voitures - Crée une nouvelle voiture
 * - PUT /api/voitures/{id} - Met à jour une voiture existante
 * - DELETE /api/voitures/{id} - Supprime une voiture
 */
@RestController
@RequestMapping("/api/voitures")
public class VoitureController {

    @Autowired
    private VoitureRepository voitureRepository;

    /**
     * Récupère toutes les voitures
     * GET /api/voitures
     */
    @GetMapping
    public ResponseEntity<List<Voiture>> getAllVoitures() {
        List<Voiture> voitures = voitureRepository.findAll();
        return ResponseEntity.ok(voitures);
    }

    /**
     * Récupère une voiture par son ID
     * GET /api/voitures/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Voiture> getVoitureById(@PathVariable Long id) {
        return voitureRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crée une nouvelle voiture
     * POST /api/voitures
     */
    @PostMapping
    public ResponseEntity<Voiture> createVoiture(@RequestBody Voiture voiture) {
        Voiture savedVoiture = voitureRepository.save(voiture);
        return ResponseEntity.ok(savedVoiture);
    }

    /**
     * Met à jour une voiture existante
     * PUT /api/voitures/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Voiture> updateVoiture(@PathVariable Long id, @RequestBody Voiture voitureDetails) {
        return voitureRepository.findById(id)
                .map(voiture -> {
                    voiture.setMarque(voitureDetails.getMarque());
                    voiture.setModele(voitureDetails.getModele());
                    voiture.setAnnee(voitureDetails.getAnnee());
                    voiture.setCouleur(voitureDetails.getCouleur());
                    voiture.setImmatriculation(voitureDetails.getImmatriculation());
                    voiture.setDisponible(voitureDetails.getDisponible());
                    Voiture updatedVoiture = voitureRepository.save(voiture);
                    return ResponseEntity.ok(updatedVoiture);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Supprime une voiture
     * DELETE /api/voitures/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVoiture(@PathVariable Long id) {
        if (voitureRepository.existsById(id)) {
            voitureRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}

