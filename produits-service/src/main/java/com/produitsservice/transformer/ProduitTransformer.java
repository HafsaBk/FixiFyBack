package com.produitsservice.transformer;

import com.produitsservice.dto.get.ProduitGetDto;
import com.produitsservice.dto.post.ProduitPostDto;
import com.produitsservice.entity.ImageProduit;
import com.produitsservice.entity.Produit;
import com.produitsservice.entity.enums.EtatProduit;

import java.util.stream.Collectors;

public class ProduitTransformer extends AbstractTransformer<ProduitPostDto, ProduitGetDto, Produit> {

    @Override
    public Produit transformPostDTOToEntity(ProduitPostDto dto) {
        if (dto == null) return null;
        return Produit.builder()
                .nom((String) dto.getNom())
                .description((String) dto.getDescription())
                .prix((Double) dto.getPrix())
                .quantiteDisponible((Integer) dto.getQuantiteDisponible())
                .etat((EtatProduit) dto.getEtat())
                .build();
    }

    @Override
    public ProduitGetDto transformEntityToDTO(Produit entity) {
        if (entity == null) return null;
        return ProduitGetDto.builder()
                .idProduit(entity.getIdProduit())
                .nom(entity.getNom())
                .description(entity.getDescription())
                .prix(entity.getPrix())
                .quantiteDisponible(entity.getQuantiteDisponible())
                .etat(entity.getEtat())
                .categorieId(entity.getCategorie() != null ? entity.getCategorie().getIdCategorie() : null)
                .fournisseurId(entity.getFournisseur() != null ? entity.getFournisseur().getIdFournisseur() : null)
                .imagesIds(entity.getImages() != null ?
                        entity.getImages().stream().map(ImageProduit::getIdImage).collect(Collectors.toList()) : null)
                .stockId(entity.getStock() != null ? entity.getStock().getIdStock() : null)
                .build();
    }

    @Override
    public Produit transformPutDTOToEntity(ProduitGetDto dto) {
        if (dto == null) return null;
        return Produit.builder()
                .idProduit((Long) dto.getIdProduit())
                .nom((String) dto.getNom())
                .description((String) dto.getDescription())
                .prix((Double) dto.getPrix())
                .quantiteDisponible((Integer) dto.getQuantiteDisponible())
                .etat((EtatProduit) dto.getEtat())
                .build();
    }
}