package com.livreursservice.dto.get;

import com.livreursservice.enums.MissionStatus;
import com.livreursservice.enums.MissionType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MissionLivraisonGetDto {
    private Long id;
    private Long livreurId;
    private Long commandeId;
    private MissionStatus status;
    private MissionType type;
    private Double montant;
    private LocalDateTime createdAt;
    private String zoneCouverture;
}
