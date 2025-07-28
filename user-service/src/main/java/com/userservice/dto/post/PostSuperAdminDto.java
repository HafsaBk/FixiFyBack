package com.userservice.dto.post;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostSuperAdminDto {
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String motDePasse;
}