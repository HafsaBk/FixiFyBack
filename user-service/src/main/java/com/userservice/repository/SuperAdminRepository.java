package com.userservice.repository;

import com.userservice.entity.Client;
import com.userservice.entity.SuperAdmin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface SuperAdminRepository extends JpaRepository<SuperAdmin, Long> {
    List<SuperAdmin> findByNom(String nom);
    List<SuperAdmin> findByPrenom(String prenom);
}