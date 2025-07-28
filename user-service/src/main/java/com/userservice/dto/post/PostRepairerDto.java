package com.userservice.dto.post;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostRepairerDto {
    private String nom;
    private String prenom;
    private String entreprise;
    private String ville;
    private String email;
    private String telephone;
    private String adresse;
    private String motDePasse;
    private List<String> specialisations;
    private List<String> marques;
    private List<String> modeles;
}