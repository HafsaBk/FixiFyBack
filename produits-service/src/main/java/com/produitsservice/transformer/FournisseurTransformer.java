package com.produitsservice.transformer;

import com.produitsservice.dto.get.FournisseurGetDto;
import com.produitsservice.dto.post.FournisseurPostDto;
import com.produitsservice.entity.Fournisseur;
import org.springframework.stereotype.Component;

@Component
public class FournisseurTransformer {

    public Fournisseur transformPostDTOToEntity(FournisseurPostDto dto) {
        Fournisseur fournisseur = new Fournisseur();
        fournisseur.setNom(dto.getNom());
        fournisseur.setAdresse(dto.getAdresse());
        fournisseur.setTelephone(dto.getTelephone());
        return fournisseur;
    }

    public FournisseurGetDto transformEntityToDTO(Fournisseur entity) {
        FournisseurGetDto dto = new FournisseurGetDto();
        dto.setIdFournisseur(entity.getIdFournisseur());
        dto.setNom(entity.getNom());
        dto.setAdresse(entity.getAdresse());
        dto.setTelephone(entity.getTelephone());
        return dto;
    }

    public Fournisseur transformPutDTOToEntity(FournisseurGetDto dto) {
        Fournisseur fournisseur = new Fournisseur();
        fournisseur.setIdFournisseur((Long) dto.getIdFournisseur());
        fournisseur.setNom(dto.getNom());
        fournisseur.setAdresse(dto.getAdresse());
        fournisseur.setTelephone(dto.getTelephone());
        return fournisseur;
    }
}
