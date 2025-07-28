package com.produitsservice.controllers;

import com.produitsservice.dto.get.FournisseurGetDto;
import com.produitsservice.dto.post.FournisseurPostDto;
import com.produitsservice.service.Implementation.FournisseurServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fournisseurs")
public class FournisseurController {

    private final FournisseurServiceImpl fournisseurService;

    public FournisseurController(FournisseurServiceImpl fournisseurService) {
        this.fournisseurService = fournisseurService;
    }

    @PostMapping
    public FournisseurGetDto create(@RequestBody FournisseurPostDto dto) {
        return fournisseurService.save(dto);
    }

    @GetMapping("/{id}")
    public FournisseurGetDto getById(@PathVariable Long id) {
        return fournisseurService.findById(id);
    }

    @GetMapping
    public List<FournisseurGetDto> getAll() {
        return fournisseurService.findAll();
    }
}
