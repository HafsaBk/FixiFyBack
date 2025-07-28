package com.produitsservice.repository;

import com.produitsservice.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    Collection<Object> findByCategorieId(Long categorieId);
}
