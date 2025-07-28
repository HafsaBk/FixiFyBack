package com.userservice.controller;

import com.userservice.entity.Admin;
import com.userservice.exception.UserNotFoundException;
import com.userservice.repository.AdminRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
public class AdminController {
    private final AdminRepository adminRepository;

    public AdminController(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @GetMapping
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    @GetMapping("/{id}")
    public Admin getAdminById(@PathVariable Long id) {
        return adminRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Admin not found with id " + id));
    }

    @GetMapping("/by-nom")
    public List<Admin> getAdminsByNom(@RequestParam String nom) {
        return adminRepository.findByNom(nom);
    }

    @GetMapping("/by-prenom")
    public List<Admin> getAdminsByPrenom(@RequestParam String prenom) {
        return adminRepository.findByPrenom(prenom);
    }

    @PostMapping
    public Admin createAdmin(@RequestBody Admin admin) {
        return adminRepository.save(admin);
    }

    @PutMapping("/{id}")
    public Admin updateAdmin(@PathVariable Long id, @RequestBody Admin adminDetails) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Admin not found with id " + id));
        admin.setNom(adminDetails.getNom());
        admin.setPrenom(adminDetails.getPrenom());
        // ... mets à jour d'autres champs si nécessaire
        return adminRepository.save(admin);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAdmin(@PathVariable Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Admin not found with id " + id));
        adminRepository.delete(admin);
        return ResponseEntity.ok().build();
    }
}