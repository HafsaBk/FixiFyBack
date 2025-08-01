package com.livreursservice.repository;

import com.livreursservice.entity.Livreur;
import com.livreursservice.enums.Disponibilite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivreurRepository extends JpaRepository<Livreur, Long> {

    List<Livreur> findByNom(String nom);

    List<Livreur> findByPrenom(String prenom);

    List<Livreur> findByZoneCouverture(String zoneCouverture);

    List<Livreur> findByDisponibilite(Disponibilite disponibilite);
}
