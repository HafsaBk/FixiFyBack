package com.produitsservice.service.facade;
import com.produitsservice.dto.get.StockGetDto;
import com.produitsservice.dto.post.StockPostDto;

public interface StockService {
    StockGetDto save(StockPostDto stockPostDto);
    StockGetDto findById(Long id);
    StockGetDto update(StockGetDto stockGetDto);
    void delete(Long id);
    StockGetDto findByProduitId(Long produitId);
    StockGetDto updateStockQuantity(Long produitId, int quantityChange);
}
