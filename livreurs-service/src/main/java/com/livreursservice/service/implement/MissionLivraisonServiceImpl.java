package com.livreursservice.service.implement;

import com.livreursservice.dto.get.MissionLivraisonGetDto;
import com.livreursservice.dto.post.MissionLivraisonPostDto;
import com.livreursservice.entity.Livreur;
import com.livreursservice.entity.MissionLivraison;
import com.livreursservice.enums.Disponibilite;
import com.livreursservice.enums.MissionStatus;
import com.livreursservice.enums.MissionType;
import com.livreursservice.exception.ResourceNotFoundException;
import com.livreursservice.repository.LivreurRepository;
import com.livreursservice.repository.MissionLivraisonRepository;
import com.livreursservice.service.facade.MissionLivraisonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MissionLivraisonServiceImpl implements MissionLivraisonService {

    private final MissionLivraisonRepository missionRepository;
    private final LivreurRepository livreurRepository;

    private MissionLivraisonGetDto toDto(MissionLivraison m) {
        MissionLivraisonGetDto dto = new MissionLivraisonGetDto();
        dto.setId(m.getId());
        dto.setLivreurId(m.getLivreur() != null ? m.getLivreur().getId() : null);
        dto.setCommandeId(m.getCommandeId());
        dto.setStatus(m.getStatus());
        dto.setType(m.getType());
        dto.setMontant(m.getMontant());
        dto.setCreatedAt(m.getCreatedAt());
        return dto;
    }

    @Override
    public MissionLivraisonGetDto createMission(MissionLivraisonPostDto dto) {
        MissionLivraison mission = MissionLivraison.builder()
                .commandeId(dto.getCommandeId())
                .montant(dto.getMontant())
                .type(dto.getType())
                .status(MissionStatus.EN_ATTENTE)
                .createdAt(LocalDateTime.now())
                .build();
        return toDto(missionRepository.save(mission));
    }

    @Override
    public MissionLivraisonGetDto updateMissionStatus(Long id, String status) {
        MissionLivraison mission = missionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mission non trouvée"));
        mission.setStatus(MissionStatus.valueOf(status));
        return toDto(missionRepository.save(mission));
    }

    @Override
    public MissionLivraisonGetDto getMission(Long id) {
        return missionRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Mission non trouvée"));
    }

    @Override
    public List<MissionLivraisonGetDto> getAllMissions() {
        return missionRepository.findAll()
                .stream().map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<MissionLivraisonGetDto> getMissionsDisponiblesParZone(String zone) {
        // Récupérer missions EN_ATTENTE sans livreur
        List<MissionLivraison> missions = missionRepository.findByStatusAndLivreurIsNull(MissionStatus.EN_ATTENTE);

        // Filtrer en local sur la zone dans l'entité MissionLivraison
        List<MissionLivraison> filtered = missions.stream()
                .filter(mission -> mission.getZone() != null && mission.getZone().equals(zone))
                .toList();;


        // Convertir en DTO
        return filtered.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public List<MissionLivraisonGetDto> getMissionsByLivreur(Long livreurId) {
        return missionRepository.findByLivreurId(livreurId)
                .stream().map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<MissionLivraisonGetDto> getHistoriqueMissions(Long livreurId, String statut) {
        MissionStatus statusEnum = MissionStatus.valueOf(statut);
        return missionRepository.findByLivreurIdAndStatus(livreurId, statusEnum)
                .stream().map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public String accepterMission(Long livreurId, Long missionId) {
        Livreur livreur = livreurRepository.findById(livreurId)
                .orElseThrow(() -> new ResourceNotFoundException("Livreur non trouvé"));

        // Compte missions EN_COURS du livreur
        long enCours = missionRepository.countByLivreurIdAndStatus(livreurId, MissionStatus.EN_COURS);

        if (enCours >= 3) {
            return "Impossible d'accepter : maximum 3 missions en cours";
        }

        MissionLivraison mission = missionRepository.findById(missionId)
                .orElseThrow(() -> new ResourceNotFoundException("Mission non trouvée"));

        if (mission.getLivreur() != null) {
            return "Mission déjà prise";
        }

        if (!livreur.getDisponibilite().equals(Disponibilite.DISPONIBLE)) {
            return "Livreur non disponible";
        }

        // Attribuer mission au livreur et changer statut en EN_COURS
        mission.setLivreur(livreur);
        mission.setStatus(MissionStatus.EN_COURS);
        missionRepository.save(mission);

        return "Mission acceptée";
    }

    @Override
    public List<MissionLivraisonGetDto> getMissionsByType(String type) {
        MissionType missionType;
        try {
            missionType = MissionType.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Type de mission invalide : " + type);
        }

        return missionRepository.findByType(missionType)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

}
