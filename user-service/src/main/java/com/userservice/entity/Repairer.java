package com.userservice.entity;

import com.userservice.enums.RepairerStatusEnum;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Repairer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String entreprise;
    private String ville;
    private String email;
    private String telephone;
    private String adresse; // localisation exacte

    private String motDePasse;

    @ElementCollection
    private List<String> specialisations; // ex: ["Smartphone", "PC"]

    @ElementCollection
    private List<String> marques; // ex: ["Apple", "Samsung"]

    @ElementCollection
    private List<String> modeles; // ex: ["iPhone 12", "Galaxy S21"]

    @Enumerated(EnumType.STRING)
    private RepairerStatusEnum status; // ACTIF, INACTIF, EN_ATTENTE, etc.

    private Double noteMoyenne;
    private Integer nombreEvaluations;

    private Double solde; // portefeuille (débiteur/créditeur)
}