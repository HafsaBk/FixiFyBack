package com.produitsservice.transformer;

import com.produitsservice.dto.get.CategorieGetDto;
import com.produitsservice.entity.Categorie;
import org.springframework.stereotype.Component;

@Component
public class CategorieTransformer extends AbstractTransformer<CategorieGetDto, CategorieGetDto, Categorie> {

    @Override
    public Categorie transformPostDTOToEntity(CategorieGetDto dto) {
        if (dto == null) {
            return null;
        } else {
            Categorie entity = new Categorie();
            entity.setId(dto.getIdCategorie());
            entity.setNom(dto.getNom());
            entity.setDescription(dto.getDescription());
            entity.setProduits(dto.getProduitList());
            return entity;
        }
    }

    @Override
    public Categorie transformPutDTOToEntity(CategorieGetDto dto) {
        // Même logique que pour transformPostDTOToEntity
        return transformPostDTOToEntity(dto);
    }

    @Override
    public CategorieGetDto transformEntityToDTO(Categorie entity) {
        if (entity == null) {
            return null;
        } else {
            CategorieGetDto dto = new CategorieGetDto();
            dto.setIdCategorie(entity.getId());
            dto.setNom(entity.getNom());
            dto.setDescription(entity.getDescription());
            dto.setProduitList(entity.getProduits());
            return dto;
        }
    }

    // Si AbstractTransformer t'oblige à surcharger ces méthodes, laisse-les à null
    @Override
    public Categorie transformDTOToEntity(CategorieGetDto dto) {
        return null;
    }

    @Override
    public CategorieGetDto transformEntityToDTO(CategorieGetDto entity) {
        return null;
    }
}