package com.produitsservice.service.facade;
import com.produitsservice.dto.get.ImageProduitGetDto;
import com.produitsservice.dto.post.ImageProduitPostDto;

import java.util.List;
public interface ImageProduitService {
    ImageProduitGetDto save(ImageProduitPostDto imageProduitPostDto);
    ImageProduitGetDto findById(Long id);
    List<ImageProduitGetDto> findAll();
    ImageProduitGetDto update(ImageProduitGetDto imageProduitGetDto);
    void delete(Long id);
    List<ImageProduitGetDto> findByProduitId(Long produitId);
}
