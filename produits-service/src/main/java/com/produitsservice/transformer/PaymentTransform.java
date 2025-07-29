package com.produitsservice.transformer;

import com.produitsservice.dto.get.ImageProduitGetDto;
import com.produitsservice.dto.get.ProduitGetDto;
import com.produitsservice.dto.post.ProduitPostDto;
import com.produitsservice.entity.ImageProduit;
import com.produitsservice.entity.Produit;

public interface PaymentTransform {
    Object transformEntityToDTO(Object entity);

    // Méthodes inutiles mais requises par AbstractTransformer (optionnelles)
    Object transformDTOToEntity(Object dto);

    Object transformPostDTOToEntity(Object dto);

    Produit transformPostDTOToEntity(ProduitPostDto dto);

    ProduitGetDto transformEntityToDTO(Produit entity);

    Produit transformPutDTOToEntity(ProduitGetDto dto);

    Object transformPutDTOToEntity(Object dto);

    ImageProduitGetDto transformEntityToDTO(ImageProduit entity);

    ImageProduit transformPutDTOToEntity(ImageProduitGetDto dto);
}
