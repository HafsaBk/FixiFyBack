package com.produitsservice.dto.post;

import com.produitsservice.entity.enums.EtatProduit;
public class ProduitPostDto {
    private String nom;
    private String description;
    private double prix;
    private int quantiteDisponible;
    private EtatProduit etat;
    private Long categorieId;
    private Long fournisseurId;
}
