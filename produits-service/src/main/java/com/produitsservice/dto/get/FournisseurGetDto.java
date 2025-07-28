package com.produitsservice.dto.get;
import java.util.List;

public class FournisseurGetDto {

    private Long idFournisseur;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
    private List<Long> produitsIds;

    public Object getIdFournisseur() {
    }
}
