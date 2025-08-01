package com.livreursservice.dto.post;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class LivreurPostDto {
    @NotBlank
    private String nom;

    @NotBlank
    private String prenom;

    @Email
    private String email;

    @NotBlank
    private String telephone;

    @NotBlank
    private String motDePasse;

    @NotBlank
    private String zoneCouverture;
}
