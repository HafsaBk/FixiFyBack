package com.livreursservice.controller;

import com.livreursservice.dto.get.LivreurGetDto;
import com.livreursservice.dto.post.LivreurPostDto;
import com.livreursservice.service.facade.LivreurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@Tag(name = "Livreurs", description = "Gestion des profils des livreurs")  // <-- annotation ajoutée ici
@RestController
@RequestMapping("/api/livreurs")
@RequiredArgsConstructor
public class LivreurController {
    private final LivreurService livreurService;

    @PostMapping
    public LivreurGetDto create(@RequestBody @Valid LivreurPostDto dto) {
        return livreurService.createLivreur(dto);
    }

    @PutMapping("/{id}")
    public LivreurGetDto update(@PathVariable Long id, @RequestBody @Valid LivreurPostDto dto) {
        return livreurService.updateLivreur(id, dto);
    }

    @GetMapping("/{id}")
    public LivreurGetDto get(@PathVariable Long id) {
        return livreurService.getLivreur(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        livreurService.deleteLivreur(id);
    }

    @GetMapping
    public List<LivreurGetDto> getAll() {
        return livreurService.getAllLivreurs();
    }
}
