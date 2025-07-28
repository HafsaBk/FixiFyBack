package com.userservice.dto.get;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetClientDto {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private Boolean compteCree;
}