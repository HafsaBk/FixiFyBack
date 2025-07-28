package com.userservice.repository;

import com.userservice.entity.Repairer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepairerRepository extends JpaRepository<Repairer, Long> {
    List<Repairer> findByNom(String nom);
    List<Repairer> findByPrenom(String prenom);
}