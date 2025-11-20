package com.mohamedbakaryyattoura.backend_ticketing.dto;

import com.mohamedbakaryyattoura.backend_ticketing.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AuthResponse {
    private String token;

    private String type = "Bearer";

    private Long id;

    private String email;

    private String nomComplet;

    private Role role;

    private Long departementId;

    private String departementNom;

}
