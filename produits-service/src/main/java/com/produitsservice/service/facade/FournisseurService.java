package com.produitsservice.service.facade;
import com.produitsservice.dto.get.FournisseurGetDto;
import com.produitsservice.dto.post.FournisseurPostDto;

import java.util.List;
public interface FournisseurService {
    FournisseurGetDto save(FournisseurPostDto fournisseurPostDto);
    FournisseurGetDto findById(Long id);
    List<FournisseurGetDto> findAll();
    FournisseurGetDto update(FournisseurGetDto fournisseurGetDto);
    void delete(Long id);
}
