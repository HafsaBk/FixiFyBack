package com.produitsservice.controllers;

import com.produitsservice.dto.get.ProduitGetDto;
import com.produitsservice.dto.post.ProduitPostDto;
import com.produitsservice.service.Implementation.ProduitServiceImpl;
import com.produitsservice.service.facade.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
@RequiredArgsConstructor
public class ProduitController {
    private final ProduitService produitService;

    @PostMapping
    public ResponseEntity<ProduitGetDto> save(@RequestBody ProduitPostDto produitPostDto) {
        return new ResponseEntity<>(produitService.save(produitPostDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProduitGetDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(produitService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<ProduitGetDto>> findAll() {
        return ResponseEntity.ok(produitService.findAll());
    }

    @GetMapping("/categorie/{categorieId}")
    public ResponseEntity<List<ProduitGetDto>> findByCategorie(@PathVariable Long categorieId) {
        return ResponseEntity.ok(produitService.findByCategorie(categorieId));
    }

    @GetMapping("/fournisseur/{fournisseurId}")
    public ResponseEntity<List<ProduitGetDto>> findByFournisseur(@PathVariable Long fournisseurId) {
        return ResponseEntity.ok(produitService.findByFournisseur(fournisseurId));
    }

    @GetMapping("/etat/{etat}")
    public ResponseEntity<List<ProduitGetDto>> findByEtat(@PathVariable String etat) {
        return ResponseEntity.ok(produitService.findByEtat(etat));
    }

    @PutMapping
    public ResponseEntity<ProduitGetDto> update(@RequestBody ProduitGetDto produitGetDto) {
        return ResponseEntity.ok(produitService.update(produitGetDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        produitService.delete(id);
        return ResponseEntity.noContent().build();
    }
}