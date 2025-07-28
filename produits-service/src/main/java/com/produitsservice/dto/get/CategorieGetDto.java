package com.produitsservice.dto.get;
import com.produitsservice.entity.Produit;
import lombok.Data;

import java.util.List;
@Data
public class CategorieGetDto {
    private Long idCategorie;
    private String nom;
    private String description;
    private List<Produit> produitList;
}
