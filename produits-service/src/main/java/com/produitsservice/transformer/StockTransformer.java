package com.produitsservice.transformer;

import com.produitsservice.dto.get.StockGetDto;
import com.produitsservice.dto.post.StockPostDto;
import com.produitsservice.entity.Stock;
import org.springframework.stereotype.Component;

@Component
public class StockTransformer extends AbstractTransformer<StockPostDto, StockGetDto, Stock> {
    @Override
    public Stock transformPostDTOToEntity(StockPostDto dto) {
        if (dto == null) return null;
        return Stock.builder()
                .quantite(dto.getQuantite())
                .statut(dto.getStatut())
                .build();
    }

    @Override
    public StockGetDto transformEntityToDTO(Stock entity) {
        if (entity == null) return null;
        return StockGetDto.builder()
                .idStock(entity.getIdStock())
                .quantite(entity.getQuantite())
                .statut(entity.getStatut())
                .produitId(entity.getProduit() != null ? entity.getProduit().getIdProduit() : null)
                .build();
    }

    @Override
    public Stock transformPutDTOToEntity(StockGetDto dto) {
        if (dto == null) return null;
        return Stock.builder()
                .idStock(dto.getIdStock())
                .quantite(dto.getQuantite())
                .statut(dto.getStatut())
                .build();
    }
}