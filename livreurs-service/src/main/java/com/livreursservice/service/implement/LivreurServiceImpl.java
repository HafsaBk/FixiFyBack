package com.livreursservice.service.implement;

import com.livreursservice.dto.get.LivreurGetDto;
import com.livreursservice.dto.post.LivreurPostDto;
import com.livreursservice.entity.Livreur;
import com.livreursservice.enums.Disponibilite;
import com.livreursservice.exception.ResourceNotFoundException;
import com.livreursservice.repository.LivreurRepository;
import com.livreursservice.service.facade.LivreurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LivreurServiceImpl implements LivreurService {
    private final LivreurRepository livreurRepository;

    private LivreurGetDto toDto(Livreur l) {
        LivreurGetDto dto = new LivreurGetDto();
        dto.setId(l.getId());
        dto.setNom(l.getNom());
        dto.setPrenom(l.getPrenom());
        dto.setEmail(l.getEmail());
        dto.setTelephone(l.getTelephone());
        dto.setZoneCouverture(l.getZoneCouverture());
        dto.setDisponibilite(l.getDisponibilite());
        return dto;
    }

    @Override
    public LivreurGetDto createLivreur(LivreurPostDto dto) {
        Livreur livreur = Livreur.builder()
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .email(dto.getEmail())
                .telephone(dto.getTelephone())
                .motDePasse(dto.getMotDePasse())
                .zoneCouverture(dto.getZoneCouverture())
                .disponibilite(Disponibilite.DISPONIBLE)
                .build();
        return toDto(livreurRepository.save(livreur));
    }

    @Override
    public LivreurGetDto updateLivreur(Long id, LivreurPostDto dto) {
        Livreur l = livreurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livreur non trouvé"));
        l.setNom(dto.getNom());
        l.setPrenom(dto.getPrenom());
        l.setEmail(dto.getEmail());
        l.setTelephone(dto.getTelephone());
        l.setMotDePasse(dto.getMotDePasse());
        l.setZoneCouverture(dto.getZoneCouverture());
        return toDto(livreurRepository.save(l));
    }

    @Override
    public void deleteLivreur(Long id) {
        if (!livreurRepository.existsById(id)) {
            throw new ResourceNotFoundException("Livreur non trouvé");
        }
        livreurRepository.deleteById(id);
    }

    @Override
    public LivreurGetDto getLivreur(Long id) {
        return livreurRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Livreur non trouvé"));
    }

    @Override
    public List<LivreurGetDto> getAllLivreurs() {
        return livreurRepository.findAll()
                .stream().map(this::toDto)
                .collect(Collectors.toList());
    }
}
