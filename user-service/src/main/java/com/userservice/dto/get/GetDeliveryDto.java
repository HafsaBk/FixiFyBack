package com.userservice.dto.get;

import com.userservice.enums.DeliveryZoneEnum;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetDeliveryDto {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private DeliveryZoneEnum zone;
    private String disponibilite;
    private Double commissionTotale;
}