package com.livreursservice.dto.post;

import com.livreursservice.enums.MissionType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MissionLivraisonPostDto {
    @NotNull
    private Long livreurId;

    @NotNull
    private Long commandeId;

    @NotNull
    private Double montant;

    @NotNull
    private MissionType type; // MARKETPLACE ou REPARATION

    private String zoneCouverture;
}
