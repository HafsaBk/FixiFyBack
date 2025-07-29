package com.produitsservice.entity;
import com.produitsservice.dto.get.ProduitGetDto;
import com.produitsservice.entity.enums.StatutStock;


import javax.persistence.*;
@Entity
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idStock;
    private int quantite;

    @Enumerated(EnumType.STRING)
    private StatutStock statut;

    @OneToOne
    @JoinColumn(name = "produit_id")
    private Produit produit;

    public static Object builder() {
        return null;
    }

    public Object getIdStock() {
        return null;
    }

    public Object getQuantite() {
        return null;
    }

    public Object getStatut() {
        return null;
    }

    public ProduitGetDto getProduit() {
        return null;
    }
}
