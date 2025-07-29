package com.produitsservice.service.Implementation;
import com.produitsservice.dto.get.CategorieGetDto;
import com.produitsservice.dto.post.CategoriePostDto;
import com.produitsservice.entity.Categorie;
import com.produitsservice.service.facade.CategorieService;
import com.produitsservice.repository.CategorieRepository;
import com.produitsservice.transformer.CategorieTransformer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategorieServiceImpl  implements CategorieService {
    private final CategorieRepository categorieRepository;
    private final com.produitsservice.service.Implementation.CategorieTransformer categorieTransformer;

    @Override
    @Transactional
    public CategorieGetDto save(CategoriePostDto categoriePostDto) {
        Categorie categorie = categorieTransformer.transformPostDTOToEntity(categoriePostDto);
        return categorieTransformer.transformEntityToDTO(categorieRepository.save(categorie));
    }

    @Override
    public CategorieGetDto findById(Long id) {
        return categorieTransformer.transformEntityToDTO(
                categorieRepository.findById(id).orElseThrow(() ->
                        new RuntimeException("Categorie not found with id: " + id))
        );
    }
    @Override
    public List<CategorieGetDto> findAll() {
        return categorieRepository.findAll().stream()
                .map(categorieTransformer::transformEntityToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CategorieGetDto update(CategorieGetDto categorieGetDto) {
        Categorie existing = categorieRepository.findById(categorieGetDto.getIdCategorie())
                .orElseThrow(() -> new RuntimeException("Categorie not found"));

        Categorie updated = categorieTransformer.transformPutDTOToEntity(categorieGetDto);
        updated.setProduits(existing.getProduits());

        return categorieTransformer.transformEntityToDTO(categorieRepository.save(updated));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        categorieRepository.deleteById(id);
    }
}
