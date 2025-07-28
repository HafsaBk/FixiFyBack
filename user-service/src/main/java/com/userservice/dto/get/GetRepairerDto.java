package com.userservice.dto.get;

import com.userservice.enums.RepairerStatusEnum;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetRepairerDto {
    private Long id;
    private String nom;
    private String prenom;
    private String entreprise;
    private String ville;
    private String email;
    private String telephone;
    private String adresse;
    private List<String> specialisations;
    private List<String> marques;
    private List<String> modeles;
    private RepairerStatusEnum status;
    private Double noteMoyenne;
    private Integer nombreEvaluations;
    private Double solde;
}