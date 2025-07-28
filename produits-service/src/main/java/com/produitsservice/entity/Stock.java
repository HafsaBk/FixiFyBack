package com.produitsservice.entity;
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
}
