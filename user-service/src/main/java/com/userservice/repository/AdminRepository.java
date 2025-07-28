package com.userservice.repository;

import com.userservice.entity.Admin;
import com.userservice.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface AdminRepository extends JpaRepository<Admin, Long> {
    List<Admin> findByNom(String nom);
    List<Admin> findByPrenom(String prenom);
}