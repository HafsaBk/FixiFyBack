package com.produitsservice.service.facade;
import com.produitsservice.dto.get.CategorieGetDto;
import com.produitsservice.dto.post.CategoriePostDto;

import java.util.List;

public interface CategorieService {
    CategorieGetDto save(CategoriePostDto categoriePostDto);
    CategorieGetDto findById(Long id);
    List<CategorieGetDto> findAll();
    CategorieGetDto update(CategorieGetDto categorieGetDto);
    void delete(Long id);
}
