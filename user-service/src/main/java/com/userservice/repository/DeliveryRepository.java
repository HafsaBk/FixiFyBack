package com.userservice.repository;

import com.userservice.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    List<Delivery> findByNom(String nom);
    List<Delivery> findByPrenom(String prenom);
}