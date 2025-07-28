
package com.produitsservice.service.facade;

import com.produitsservice.dto.get.ProduitGetDto;
import com.produitsservice.dto.post.ProduitPostDto;
import java.util.List;

public interface ProduitService {
    ProduitGetDto save(ProduitPostDto produitPostDto);
    ProduitGetDto findById(Long id);
    List<ProduitGetDto> findAll();
    List<ProduitGetDto> findByCategorie(Long categorieId);
    List<ProduitGetDto> findByFournisseur(Long fournisseurId);
    List<ProduitGetDto> findByEtat(String etat);
    ProduitGetDto update(ProduitGetDto produitGetDto);
    void delete(Long id);
}
