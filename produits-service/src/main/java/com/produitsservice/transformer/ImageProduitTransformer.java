package com.produitsservice.transformer;
import com.produitsservice.dto.get.ImageProduitGetDto;
import com.produitsservice.dto.post.ImageProduitPostDto;
import com.produitsservice.entity.ImageProduit;
import org.springframework.stereotype.Component;
@Component
public class ImageProduitTransformer extends AbstractTransformer<ImageProduitPostDto, ImageProduitGetDto, ImageProduit> {
    @Override
    public ImageProduit transformPostDTOToEntity(ImageProduitPostDto dto) {
        return ImageProduit.builder()
                .url(dto.getUrl())
                .build();
    }
    @Override
    public ImageProduitGetDto transformEntityToDTO(ImageProduit entity) {
        return ImageProduitGetDto.builder()
                .idImage(entity.getIdImage())
                .url(entity.getUrl())
                .produitId(entity.getProduit() != null ? entity.getProduit().getIdProduit() : null)
                .build();
    }

    @Override
    public ImageProduit transformPutDTOToEntity(ImageProduitGetDto dto) {
        return ImageProduit.builder()
                .idImage(dto.getIdImage())
                .url(dto.getUrl())
                .build();
    }
}
