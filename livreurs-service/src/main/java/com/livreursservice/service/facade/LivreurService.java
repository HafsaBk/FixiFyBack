package com.livreursservice.service.facade;

import com.livreursservice.dto.get.LivreurGetDto;
import com.livreursservice.dto.post.LivreurPostDto;

import java.util.List;

public interface LivreurService {
    LivreurGetDto createLivreur(LivreurPostDto dto);
    LivreurGetDto updateLivreur(Long id, LivreurPostDto dto);
    void deleteLivreur(Long id);
    LivreurGetDto getLivreur(Long id);
    List<LivreurGetDto> getAllLivreurs();
}
