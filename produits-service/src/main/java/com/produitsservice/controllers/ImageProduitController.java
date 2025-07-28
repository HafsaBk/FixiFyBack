package com.produitsservice.controllers;
import com.produitsservice.dto.get.ImageProduitGetDto;
import com.produitsservice.dto.post.ImageProduitPostDto;
import com.produitsservice.service.facade.ImageProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/images")
@RequiredArgsConstructor
public class ImageProduitController {
    private final ImageProduitService imageProduitService;

    @PostMapping
    public ResponseEntity<ImageProduitGetDto> save(@RequestBody ImageProduitPostDto imageProduitPostDto) {
        return new ResponseEntity<>(imageProduitService.save(imageProduitPostDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImageProduitGetDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(imageProduitService.findById(id));
    }
    @GetMapping
    public ResponseEntity<List<ImageProduitGetDto>> findAll() {
        return ResponseEntity.ok(imageProduitService.findAll());
    }

    @GetMapping("/produit/{produitId}")
    public ResponseEntity<List<ImageProduitGetDto>> findByProduitId(@PathVariable Long produitId) {
        return ResponseEntity.ok(imageProduitService.findByProduitId(produitId));
    }

    @PutMapping
    public ResponseEntity<ImageProduitGetDto> update(@RequestBody ImageProduitGetDto imageProduitGetDto) {
        return ResponseEntity.ok(imageProduitService.update(imageProduitGetDto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        imageProduitService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
