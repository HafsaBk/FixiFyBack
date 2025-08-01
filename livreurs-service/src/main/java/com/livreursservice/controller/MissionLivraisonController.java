package com.livreursservice.controller;

import com.livreursservice.dto.get.MissionLivraisonGetDto;
import com.livreursservice.dto.post.MissionLivraisonPostDto;
import com.livreursservice.service.facade.MissionLivraisonService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Missions Livraison", description = "Gestion des missions de livraison marketplace ou réparation")
@RestController
@RequestMapping("/api/missions-livraison")
@RequiredArgsConstructor
public class MissionLivraisonController {
    private final MissionLivraisonService missionService;

    @PostMapping
    public MissionLivraisonGetDto create(@RequestBody @Valid MissionLivraisonPostDto dto) {
        return missionService.createMission(dto);
    }

    @PutMapping("/{id}/status")
    public MissionLivraisonGetDto updateStatus(@PathVariable Long id, @RequestParam String status) {
        return missionService.updateMissionStatus(id, status);
    }

    @GetMapping("/{id}")
    public MissionLivraisonGetDto get(@PathVariable Long id) {
        return missionService.getMission(id);
    }

    @GetMapping
    public List<MissionLivraisonGetDto> getAll() {
        return missionService.getAllMissions();
    }

    @GetMapping("/livreur/{livreurId}")
    public List<MissionLivraisonGetDto> getByLivreur(@PathVariable Long livreurId) {
        return missionService.getMissionsByLivreur(livreurId);
    }

    @GetMapping("/type")
    public List<MissionLivraisonGetDto> getByType(@RequestParam String type) {
        return missionService.getMissionsByType(type);
    }
}
