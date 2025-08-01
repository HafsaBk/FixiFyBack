package com.livreursservice.service.facade;

import com.livreursservice.dto.get.MissionLivraisonGetDto;
import com.livreursservice.dto.post.MissionLivraisonPostDto;

import java.util.List;

public interface MissionLivraisonService {

    MissionLivraisonGetDto createMission(MissionLivraisonPostDto dto);

    MissionLivraisonGetDto updateMissionStatus(Long id, String status);

    MissionLivraisonGetDto getMission(Long id);

    List<MissionLivraisonGetDto> getAllMissions();

    // Missions disponibles dans la zone du livreur (statut EN_ATTENTE, sans livreur affecté)
    List<MissionLivraisonGetDto> getMissionsDisponiblesParZone(String zone);

    List<MissionLivraisonGetDto> getMissionsByLivreur(Long livreurId);

    // Historique missions filtré par statut
    List<MissionLivraisonGetDto> getHistoriqueMissions(Long livreurId, String statut);

    // Accepter une mission (avec contrôle dispo, max 3 missions EN_COURS)
    String accepterMission(Long livreurId, Long missionId);
    List<MissionLivraisonGetDto> getMissionsByType(String type);

}
