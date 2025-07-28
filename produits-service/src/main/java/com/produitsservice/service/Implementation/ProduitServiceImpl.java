package com.produitsservice.service.Implementation;

import com.produitsservice.dto.get.ProduitGetDto;
import com.produitsservice.dto.post.ProduitPostDto;
import com.produitsservice.entity.Categorie;
import com.produitsservice.entity.Fournisseur;
import com.produitsservice.entity.Produit;
import com.produitsservice.entity.StatutStock;
import com.produitsservice.entity.Stock;
import com.produitsservice.facade.ProduitService;
import com.produitsservice.repository.CategorieRepository;
import com.produitsservice.repository.FournisseurRepository;
import com.produitsservice.repository.ProduitRepository;
import com.produitsservice.repository.StockRepository;
import com.produitsservice.transformer.ProduitTransformer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProduitServiceImpl implements ProduitService {

    private final ProduitRepository produitRepository;
    private final CategorieRepository categorieRepository;
    private final FournisseurRepository fournisseurRepository;
    private final StockRepository stockRepository;
    private final ProduitTransformer produitTransformer;

    @Override
    @Transactional
    public ProduitGetDto save(ProduitPostDto produitPostDto) {
        Categorie categorie = categorieRepository.findById(produitPostDto.getCategorieId())
                .orElseThrow(() -> new RuntimeException("Categorie not found"));

        Fournisseur fournisseur = fournisseurRepository.findById(produitPostDto.getFournisseurId())
                .orElseThrow(() -> new RuntimeException("Fournisseur not found"));

        Produit produit = produitTransformer.transformPostDTOToEntity(produitPostDto);
        produit.setCategorie(categorie);
        produit.setFournisseur(fournisseur);

        Produit savedProduit = produitRepository.save(produit);

        // Create stock for the product
        Stock stock = Stock.builder()
                .quantite(produitPostDto.getQuantiteDisponible())
                .statut(produitPostDto.getQuantiteDisponible() > 0 ?
                        StatutStock.EN_STOCK : StatutStock.RUPTURE_STOCK)
                .produit(savedProduit)
                .build();
        stockRepository.save(stock);
        savedProduit.setStock(stock);

        return produitTransformer.transformEntityToDTO(savedProduit);
    }

    @Override
    public ProduitGetDto findById(Long id) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit not found with id: " + id));
        return produitTransformer.transformEntityToDTO(produit);
    }

    @Override
    public List<ProduitGetDto> findAll() {
        return produitRepository.findAll().stream()
                .map(produitTransformer::transformEntityToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ProduitGetDto update(ProduitGetDto produitGetDto) {
        Produit existing = produitRepository.findById(produitGetDto.getIdProduit())
                .orElseThrow(() -> new RuntimeException("Produit not found"));

        Categorie categorie = categorieRepository.findById(produitGetDto.getCategorieId())
                .orElseThrow(() -> new RuntimeException("Categorie not found"));

        Fournisseur fournisseur = fournisseurRepository.findById(produitGetDto.getFournisseurId())
                .orElseThrow(() -> new RuntimeException("Fournisseur not found"));

        Produit updated = produitTransformer.transformPutDTOToEntity(produitGetDto);
        updated.setCategorie(categorie);
        updated.setFournisseur(fournisseur);
        updated.setImages(existing.getImages());
        updated.setStock(existing.getStock());

        return produitTransformer.transformEntityToDTO(produitRepository.save(updated));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        produitRepository.deleteById(id);
    }

    @Override
    public List<ProduitGetDto> findByCategorie(Long categorieId) {
        return produitRepository.findByCategorieId(categorieId).stream()
                .map(produitTransformer::transformEntityToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProduitGetDto> findByFournisseur(Long fournisseurId) {
        return produitRepository.findByFournisseurId(fournisseurId).stream()
                .map(produitTransformer::transformEntityToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProduitGetDto> findByEtat(String etat) {
        return produitRepository.findByEtat(etat).stream()
                .map(produitTransformer::transformEntityToDTO)
                .collect(Collectors.toList());
    }
}