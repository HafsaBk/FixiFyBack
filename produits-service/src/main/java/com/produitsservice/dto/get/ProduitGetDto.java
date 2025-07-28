package com.produitsservice.dto.get;
import com.produitsservice.entity.enums.EtatProduit;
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
}
