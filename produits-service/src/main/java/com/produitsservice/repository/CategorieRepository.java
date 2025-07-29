package com.produitsservice.repository;

import java.util.Optional;

public interface CategorieRepository {
    Optional<Object> findById(Long id);
}
