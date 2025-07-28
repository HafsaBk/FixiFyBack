package com.userservice.repository;

import com.userservice.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {
    List<Client> findByNom(String nom);
    List<Client> findByPrenom(String prenom);
}