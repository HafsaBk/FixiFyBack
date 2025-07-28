package com.produitsservice.entity;
import com.produitsservice.entity.enums.EtatProduit;

import javax.persistence.*;
import java.util.List;

@Entity
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProduit;
    private String nom;
    private String description;
    private double prix;
    private int quantiteDisponible;

    @Enumerated(EnumType.STRING)
    private EtatProduit etat;

    @ManyToOne
    private Categorie categorie;

    @ManyToOne
    private Fournisseur fournisseur;

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL)
    private List<ImageProduit> images;

    @OneToOne(mappedBy = "produit", cascade = CascadeType.ALL)
    private Stock stock;
}
