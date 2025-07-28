package com.produitsservice.controllers;
import com.produitsservice.dto.get.CategorieGetDto;
import com.produitsservice.dto.post.CategoriePostDto;
import com.produitsservice.service.facade.CategorieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategorieController {
    private final CategorieService categorieService;

    @PostMapping
    public ResponseEntity<CategorieGetDto> save(@RequestBody CategoriePostDto categoriePostDto) {
        return new ResponseEntity<>(categorieService.save(categoriePostDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategorieGetDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(categorieService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<CategorieGetDto>> findAll() {
        return ResponseEntity.ok(categorieService.findAll());
    }
    @PutMapping
    public ResponseEntity<CategorieGetDto> update(@RequestBody CategorieGetDto categorieGetDto) {
        return ResponseEntity.ok(categorieService.update(categorieGetDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categorieService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
