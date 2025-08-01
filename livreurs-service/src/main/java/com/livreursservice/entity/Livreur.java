package com.livreursservice.entity;

import jakarta.persistence.*;
import lombok.*;

import com.livreursservice.enums.Disponibilite;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Livreur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String motDePasse;
    private String zoneCouverture;

    @Enumerated(EnumType.STRING)
    private Disponibilite disponibilite;

    @OneToMany(mappedBy = "livreur")
    private List<MissionLivraison> missions;


}
