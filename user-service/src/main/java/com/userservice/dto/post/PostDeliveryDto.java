package com.userservice.dto.post;

import com.userservice.enums.DeliveryZoneEnum;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostDeliveryDto {
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private DeliveryZoneEnum zone;
    private String disponibilite;
    private String motDePasse;
}