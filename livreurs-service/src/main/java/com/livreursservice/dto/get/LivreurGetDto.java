package com.livreursservice.dto.get;


import com.livreursservice.enums.Disponibilite;
import lombok.Data;

@Data
public class LivreurGetDto {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String zoneCouverture;
    private Disponibilite disponibilite;
}
