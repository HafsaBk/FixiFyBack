package com.userservice.entity;

import com.userservice.enums.DeliveryZoneEnum;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Delivery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String telephone;
    private String email;

    @Enumerated(EnumType.STRING)
    private DeliveryZoneEnum zone;

    private String disponibilite; // Peut être détaillé (JSON, String, ou table à part)
    private Double commissionTotale; // Total des commissions cumulées
}