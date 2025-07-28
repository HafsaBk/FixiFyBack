package com.userservice.controller;

import com.userservice.entity.SuperAdmin;
import com.userservice.exception.UserNotFoundException;
import com.userservice.repository.SuperAdminRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/superadmins")
public class SuperAdminController {
    private final SuperAdminRepository superAdminRepository;

    public SuperAdminController(SuperAdminRepository superAdminRepository) {
        this.superAdminRepository = superAdminRepository;
    }

    @GetMapping
    public List<SuperAdmin> getAllSuperAdmins() {
        return superAdminRepository.findAll();
    }

    @GetMapping("/{id}")
    public SuperAdmin getSuperAdminById(@PathVariable Long id) {
        return superAdminRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("SuperAdmin not found with id " + id));
    }

    @GetMapping("/by-nom")
    public List<SuperAdmin> getSuperAdminsByNom(@RequestParam String nom) {
        return superAdminRepository.findByNom(nom);
    }

    @GetMapping("/by-prenom")
    public List<SuperAdmin> getSuperAdminsByPrenom(@RequestParam String prenom) {
        return superAdminRepository.findByPrenom(prenom);
    }

    @PostMapping
    public SuperAdmin createSuperAdmin(@RequestBody SuperAdmin superAdmin) {
        return superAdminRepository.save(superAdmin);
    }

    @PutMapping("/{id}")
    public SuperAdmin updateSuperAdmin(@PathVariable Long id, @RequestBody SuperAdmin superAdminDetails) {
        SuperAdmin superAdmin = superAdminRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("SuperAdmin not found with id " + id));
        superAdmin.setNom(superAdminDetails.getNom());
        superAdmin.setPrenom(superAdminDetails.getPrenom());
        // ... mets à jour d'autres champs si nécessaire
        return superAdminRepository.save(superAdmin);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSuperAdmin(@PathVariable Long id) {
        SuperAdmin superAdmin = superAdminRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("SuperAdmin not found with id " + id));
        superAdminRepository.delete(superAdmin);
        return ResponseEntity.ok().build();
    }
}