package com.userservice.controller;

import com.userservice.entity.Repairer;
import com.userservice.exception.UserNotFoundException;
import com.userservice.repository.RepairerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/repairers")
public class RepairerController {
    private final RepairerRepository repairerRepository;

    public RepairerController(RepairerRepository repairerRepository) {
        this.repairerRepository = repairerRepository;
    }

    @GetMapping
    public List<Repairer> getAllRepairers() {
        return repairerRepository.findAll();
    }

    @GetMapping("/{id}")
    public Repairer getRepairerById(@PathVariable Long id) {
        return repairerRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Repairer not found with id " + id));
    }

    // Exemples de recherche par nom ou prénom si tu ajoutes ces méthodes dans le repository
    @GetMapping("/by-nom")
    public List<Repairer> getRepairersByNom(@RequestParam String nom) {
        return repairerRepository.findByNom(nom);
    }

    @GetMapping("/by-prenom")
    public List<Repairer> getRepairersByPrenom(@RequestParam String prenom) {
        return repairerRepository.findByPrenom(prenom);
    }

    @PostMapping
    public Repairer createRepairer(@RequestBody Repairer repairer) {
        return repairerRepository.save(repairer);
    }

    @PutMapping("/{id}")
    public Repairer updateRepairer(@PathVariable Long id, @RequestBody Repairer repairerDetails) {
        Repairer repairer = repairerRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Repairer not found with id " + id));
        repairer.setNom(repairerDetails.getNom());
        repairer.setPrenom(repairerDetails.getPrenom());
        // ... mets à jour d'autres champs si nécessaire
        return repairerRepository.save(repairer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRepairer(@PathVariable Long id) {
        Repairer repairer = repairerRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Repairer not found with id " + id));
        repairerRepository.delete(repairer);
        return ResponseEntity.ok().build();
    }
}