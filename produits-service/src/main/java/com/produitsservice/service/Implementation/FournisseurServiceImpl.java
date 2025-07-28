package com.produitsservice.service.Implementation;

import com.produitsservice.dto.get.FournisseurGetDto;
import com.produitsservice.dto.post.FournisseurPostDto;
import com.produitsservice.entity.Fournisseur;
import com.produitsservice.repository.FournisseurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.produitsservice.transformer.FournisseurTransformer;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class FournisseurServiceImpl {

    private final FournisseurRepository fournisseurRepository;
    private final FournisseurTransformer fournisseurTransformer;

    public FournisseurServiceImpl(FournisseurRepository fournisseurRepository,
                                  FournisseurTransformer fournisseurTransformer) {
        this.fournisseurRepository = fournisseurRepository;
        this.fournisseurTransformer = fournisseurTransformer;
    }

    @Transactional
    public FournisseurGetDto save(FournisseurPostDto fournisseurPostDto) {
        Fournisseur fournisseur = fournisseurTransformer.transformPostDTOToEntity(fournisseurPostDto);
        return fournisseurTransformer.transformEntityToDTO(fournisseurRepository.save(fournisseur));
    }

    @Transactional(readOnly = true)
    public FournisseurGetDto findById(Long id) {
        return fournisseurTransformer.transformEntityToDTO(
                fournisseurRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Fournisseur not found with id: " + id))
        );
    }

    @Transactional(readOnly = true)
    public List<FournisseurGetDto> findAll() {
        return fournisseurRepository.findAll().stream()
                .map(fournisseurTransformer::transformEntityToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public FournisseurGetDto update(FournisseurGetDto fournisseurGetDto) {
        Fournisseur existing = fournisseurRepository.findById((Long) fournisseurGetDto.getIdFournisseur())
                .orElseThrow(() -> new RuntimeException("Fournisseur not found"));

        Fournisseur updated = fournisseurTransformer.transformPutDTOToEntity(fournisseurGetDto);
        updated.setProduits(existing.getProduits());

        return fournisseurTransformer.transformEntityToDTO(fournisseurRepository.save(updated));
    }

    @Transactional
    public void delete(Long id) {
        if (!fournisseurRepository.existsById(id)) {
            throw new RuntimeException("Fournisseur not found with id: " + id);
        }
        fournisseurRepository.deleteById(id);
    }
}