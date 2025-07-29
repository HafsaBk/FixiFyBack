package com.produitsservice.entity;
import com.produitsservice.entity.enums.EtatProduit;

import javax.persistence.*;
import java.util.Collection;
import java.util.List;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Builder
public class Produit {
    private Long idProduit;
    private String nom;
    private String description;
    private double prix;
    private int quantiteDisponible;
    private EtatProduit etat;
    private Categorie categorie;
    private Fournisseur fournisseur;
    private List<ImageProduit> images;
    private Stock stock;
}