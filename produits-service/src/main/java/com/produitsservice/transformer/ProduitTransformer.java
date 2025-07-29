package com.produitsservice.transformer;
import com.produitsservice.dto.get.ProduitGetDto;
import com.produitsservice.dto.post.ProduitPostDto;
import com.produitsservice.entity.ImageProduit;
import com.produitsservice.entity.Produit;

import java.util.stream.Collectors;
public  class ProduitTransformer extends AbstractTransformer<ProduitPostDto, ProduitGetDto, Produit> {
    @Override
    public Produit transformPostDTOToEntity(ProduitPostDto dto) {
        return Produit.builder()
                .nom(dto.getNom())
                .description(dto.getDescription())
                .prix(dto.getPrix())
                .quantiteDisponible(dto.getQuantiteDisponible())
                .etat(dto.getEtat())
                .build();
    }

    @Override
    public ProduitGetDto transformEntityToDTO(Produit entity) {
        return ProduitGetDto.builder()
                .idProduit(entity.getIdProduit())
                .nom(entity.getNom())
                .description(entity.getDescription())
                .prix(entity.getPrix())
                .quantiteDisponible(entity.getQuantiteDisponible())
                .etat(entity.getEtat())
                .categorieId(entity.getCategorie() != null ? entity.getCategorie().getClass() : null)
                .fournisseurId(entity.getFournisseur() != null ? entity.getFournisseur().getIdFournisseur() : null)
                .imagesIds(entity.getImages() != null ?
                        entity.getImages().stream().map(ImageProduit::getIdImage).collect(Collectors.toList()) : null)
                .stockId(entity.getStock() != null ? entity.getStock().getIdStock() : null)
                .build();
    }

    @Override
    public Produit transformPutDTOToEntity(ProduitGetDto dto) {
        return Produit.builder()
                .idProduit(dto.getIdProduit())
                .nom(dto.getNom())
                .description(dto.getDescription())
                .prix(dto.getPrix())
                .quantiteDisponible(dto.getQuantiteDisponible())
                .etat(dto.getEtat())
                .build();
    }

    @Override
    public ProduitGetDto transformDTOToEntity(ProduitPostDto dto) {
        return null;
    }

    @Override
    public ProduitPostDto transformEntityToDTO(ProduitGetDto entity) {
        return null;
    }
}