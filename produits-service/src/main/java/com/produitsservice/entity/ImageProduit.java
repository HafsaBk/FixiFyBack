package com.produitsservice.entity;
import lombok.Data;

import javax.persistence.*;
@Entity
@Data
public class ImageProduit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idImage;
    private String url;

    @ManyToOne
    private Produit produit;

    public static com.stripe.net.StripeRequest builder() {
        return null;
    }
}
