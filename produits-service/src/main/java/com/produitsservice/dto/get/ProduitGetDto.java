package com.produitsservice.dto.get;
import com.produitsservice.entity.enums.EtatProduit;

import java.util.List;

public class ProduitGetDto {
    private Long idProduit;
    private String nom;
    private String description;
    private double prix;
    private int quantiteDisponible;
    private EtatProduit etat;
    private Long categorieId;
    private Long fournisseurId;
    private List<Long> imagesIds;
    private Long stockId;

    public static Object builder() {
        return null;
    }

    public Object getIdProduit() {
        return null;
    }

    public Object getDescription() {
        return null;
    }

    public Object getQuantiteDisponible() {
        return null;
    }

    public Object getEtat() {
        return null;
    }

    public Object getPrix() {
        return null;
    }

    public Object getNom() {
        return null;
    }
}
