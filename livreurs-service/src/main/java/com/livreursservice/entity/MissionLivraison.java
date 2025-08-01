package com.livreursservice.entity;

import com.livreursservice.enums.MissionStatus;
import com.livreursservice.enums.MissionType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MissionLivraison {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long commandeId;

    @Enumerated(EnumType.STRING)
    private MissionStatus status;

    @Enumerated(EnumType.STRING)
    private MissionType type;

    private Double montant;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "livreur_id")
    private Livreur livreur;

    private String zoneCouverture;

    public String getZone() {
        return this.zoneCouverture;
    }


}
