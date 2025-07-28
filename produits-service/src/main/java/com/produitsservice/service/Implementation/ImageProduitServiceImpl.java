package com.produitsservice.service.Implementation;

import com.produitsservice.dto.get.ImageProduitGetDto;
import com.produitsservice.dto.post.ImageProduitPostDto;
import com.produitsservice.entity.ImageProduit;
import com.produitsservice.entity.Produit;
import com.produitsservice.repository.ImageProduitRepository;
import com.produitsservice.repository.ProduitRepository;
import com.produitsservice.service.facade.ImageProduitService;
import com.produitsservice.transformer.ImageProduitTransformer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ImageProduitServiceImpl implements ImageProduitService {
    private final ImageProduitRepository imageProduitRepository;
    private final ProduitRepository produitRepository;
    private final ImageProduitTransformer imageProduitTransformer;

    @Override
    @Transactional
    public ImageProduitGetDto save(ImageProduitPostDto imageProduitPostDto) {
        Produit produit = produitRepository.findById(imageProduitPostDto.getProduitId())
                .orElseThrow(() -> new RuntimeException("Produit not found"));

        ImageProduit imageProduit = imageProduitTransformer.transformPostDTOToEntity(imageProduitPostDto);
        imageProduit.setProduit(produit);
        return imageProduitTransformer.transformEntityToDTO(imageProduitRepository.save(imageProduit));
    }

    @Override
    public ImageProduitGetDto findById(Long id) {
        return imageProduitTransformer.transformEntityToDTO(
                imageProduitRepository.findById(id).orElseThrow(() ->
                        new RuntimeException("ImageProduit not found with id: " + id))
        );
    }

    @Override
    public List<ImageProduitGetDto> findAll() {
        return imageProduitRepository.findAll().stream()
                .map(imageProduitTransformer::transformEntityToDTO)
                .collect(Collectors.toList());
    }
    @Override
    @Transactional
    public ImageProduitGetDto update(ImageProduitGetDto imageProduitGetDto) {
        ImageProduit existing = imageProduitRepository.findById(imageProduitGetDto.getIdImage())
                .orElseThrow(() -> new RuntimeException("ImageProduit not found"));

        ImageProduit updated = imageProduitTransformer.transformPutDTOToEntity(imageProduitGetDto);
        updated.setProduit(existing.getProduit());

        return imageProduitTransformer.transformEntityToDTO(imageProduitRepository.save(updated));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        imageProduitRepository.deleteById(id);
    }
    @Override
    public List<ImageProduitGetDto> findByProduitId(Long produitId) {
        return imageProduitRepository.findByProduitId(produitId).stream()
                .map(imageProduitTransformer::transformEntityToDTO)
                .collect(Collectors.toList());
    }
}
