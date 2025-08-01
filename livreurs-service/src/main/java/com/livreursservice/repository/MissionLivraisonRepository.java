package com.livreursservice.repository;

import com.livreursservice.entity.MissionLivraison;
import com.livreursservice.enums.MissionStatus;
import com.livreursservice.enums.MissionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;



public interface MissionLivraisonRepository extends JpaRepository<MissionLivraison, Long> {
    List<MissionLivraison> findByLivreurId(Long livreurId);
    List<MissionLivraison> findByStatus(MissionStatus status);
    List<MissionLivraison> findByType(MissionType type);

    // Missions dispo (non prises)
    List<MissionLivraison> findByStatusAndLivreurIsNull(MissionStatus status);

    // Historique missions par livreur et statut
    List<MissionLivraison> findByLivreurIdAndStatus(Long livreurId, MissionStatus status);

    // Nombre missions en cours d’un livreur
    long countByLivreurIdAndStatus(Long livreurId, MissionStatus status);
}

