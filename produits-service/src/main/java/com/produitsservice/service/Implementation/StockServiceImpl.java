package com.produitsservice.service.Implementation;
import com.produitsservice.dto.get.StockGetDto;
import com.produitsservice.dto.post.StockPostDto;
import com.produitsservice.entity.Produit;
import com.produitsservice.entity.Stock;
import com.produitsservice.facade.StockService;
import com.produitsservice.repository.ProduitRepository;
import com.produitsservice.repository.StockRepository;
import com.produitsservice.transformer.StockTransformer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService{
    private final StockRepository stockRepository;
    private final ProduitRepository produitRepository;
    private final StockTransformer stockTransformer;

    @Override
    @Transactional
    public StockGetDto save(StockPostDto stockPostDto) {
        Produit produit = produitRepository.findById(stockPostDto.getProduitId())
                .orElseThrow(() -> new RuntimeException("Produit not found"));

        Stock stock = stockTransformer.transformPostDTOToEntity(stockPostDto);
        stock.setProduit(produit);

        return stockTransformer.transformEntityToDTO(stockRepository.save(stock));
    }
    @Override
    public StockGetDto findById(Long id) {
        return stockTransformer.transformEntityToDTO(
                stockRepository.findById(id).orElseThrow(() ->
                        new RuntimeException("Stock not found with id: " + id))
        );
    }

    @Override
    @Transactional
    public StockGetDto update(StockGetDto stockGetDto) {
        Stock existing = stockRepository.findById(stockGetDto.getIdStock())
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        Stock updated = stockTransformer.transformPutDTOToEntity(stockGetDto);
        updated.setProduit(existing.getProduit());

        return stockTransformer.transformEntityToDTO(stockRepository.save(updated));
    }
    @Override
    @Transactional
    public void delete(Long id) {
        stockRepository.deleteById(id);
    }

    @Override
    public StockGetDto findByProduitId(Long produitId) {
        return stockTransformer.transformEntityToDTO(
                stockRepository.findByProduitId(produitId)
                        .orElseThrow(() -> new RuntimeException("Stock not found for product id: " + produitId))
        );
    }

    @Override
    @Transactional
    public StockGetDto updateStockQuantity(Long produitId, int quantityChange) {
        Stock stock = stockRepository.findByProduitId(produitId)
                .orElseThrow(() -> new RuntimeException("Stock not found for product"));
        int newQuantity = stock.getQuantite() + quantityChange;
        stock.setQuantite(newQuantity);

        if (newQuantity <= 0) {
            stock.setStatut(StatutStock.RUPTURE_STOCK);
        } else {
            stock.setStatut(StatutStock.EN_STOCK);
        }

        return stockTransformer.transformEntityToDTO(stockRepository.save(stock));
    }
}
