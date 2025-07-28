package com.produitsservice.controllers;
import com.produitsservice.dto.get.StockGetDto;
import com.produitsservice.dto.post.StockPostDto;
import com.produitsservice.service.facade.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class StockController {
    private final StockService stockService;

    @PostMapping
    public ResponseEntity<StockGetDto> save(@RequestBody StockPostDto stockPostDto) {
        return new ResponseEntity<>(stockService.save(stockPostDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockGetDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(stockService.findById(id));
    }

    @GetMapping("/produit/{produitId}")
    public ResponseEntity<StockGetDto> findByProduitId(@PathVariable Long produitId) {
        return ResponseEntity.ok(stockService.findByProduitId(produitId));
    }
    @PutMapping("/update-quantity/{produitId}/{quantityChange}")
    public ResponseEntity<StockGetDto> updateStockQuantity(
            @PathVariable Long produitId,
            @PathVariable int quantityChange) {
        return ResponseEntity.ok(stockService.updateStockQuantity(produitId, quantityChange));
    }

    @PutMapping
    public ResponseEntity<StockGetDto> update(@RequestBody StockGetDto stockGetDto) {
        return ResponseEntity.ok(stockService.update(stockGetDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        stockService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

