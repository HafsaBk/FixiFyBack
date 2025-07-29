package com.produitsservice.transformer;

import com.produitsservice.dto.get.PaymentGetDto;
import com.produitsservice.dto.get.ProduitGetDto;
import com.produitsservice.dto.post.PaymentPostDto;
import com.produitsservice.dto.post.ProduitPostDto;
import com.produitsservice.entity.Payment;
import com.produitsservice.entity.Produit;

public interface AbstractTransform {
    Payment transformPostDTOToEntity(PaymentPostDto dto);

    Payment transformPostDTOToEntity(Object dto);

    PaymentGetDto transformEntityToDTO(Payment entity);

    Produit transformPostDTOToEntity(ProduitPostDto dto);

    ProduitGetDto transformEntityToDTO(Produit entity);

    Produit transformPutDTOToEntity(ProduitGetDto dto);

    Object transformEntityToDTO(Object entity);

    // Les méthodes abstraites inutiles peuvent être laissées vides ou retourner null
    Object transformDTOToEntity(Object dto);

    Object transformPutDTOToEntity(Object dto);
}
