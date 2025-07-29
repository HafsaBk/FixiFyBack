package com.produitsservice.dto.post;

import com.produitsservice.entity.enums.EtatProduit;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class ProduitPostDto {
    private String nom;
    private String description;
    private double prix;
    private int quantiteDisponible;
    private EtatProduit etat;
    private Long categorieId;
    private Long fournisseurId;

    public Object getNom() {
        return null;
    }

    public Object getDescription() {
        return null;
    }

    public Object getQuantiteDisponible() {
        return null;
    }

    public Object getPrix() {
        return null;
    }

    public Object getEtat() {
        return null;
    }
}
