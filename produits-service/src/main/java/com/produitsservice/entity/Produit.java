package com.produitsservice.entity;
import com.produitsservice.entity.enums.EtatProduit;

import javax.persistence.*;
import java.util.Collection;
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

    public static Object builder() {
        return null;
    }

    public Object getIdProduit() {
        return null;
    }

    public Object getNom() {
        return null;
    }

    public Object getDescription() {
        return null;
    }

    public Object getPrix() {
        return null;
    }

    public Object getQuantiteDisponible() {
        return null;
    }

    public Object getEtat() {
        return null;
    }

    public Object getCategorie() {
        return null;
    }

    public Fournisseur getFournisseur() {
        return null;
    }

    public Collection<Object> getImages() {
        return null;
    }

    public Object getStock() {
        return null;
    }
}