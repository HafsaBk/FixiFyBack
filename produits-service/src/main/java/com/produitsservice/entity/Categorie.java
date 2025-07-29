package com.produitsservice.entity;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.Builder;

@Getter
@Setter
@Builder
@Entity
public class Categorie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCategorie;
    private String nom;
    private String description;

    @OneToMany(mappedBy = "categorie")
    private List<Produit> produits;

    public Long getId() { return idCategorie; }
    public void setId(Long id) { this.idCategorie = idCategorie; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<Produit> getProduits() { return produits; }
    public void setProduits(List<Produit> produits) { this.produits = produits; }

    public Categorie(Long idCategorie, String nom , String description)
    {
        this.idCategorie=idCategorie;
        this.nom=nom;
        this.description=description;
        this.produits = new ArrayList<>();
    }
    public Categorie()
    {

    }
}
