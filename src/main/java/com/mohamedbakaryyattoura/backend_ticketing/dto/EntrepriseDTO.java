package com.mohamedbakaryyattoura.backend_ticketing.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Entreprise;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)

public class EntrepriseDTO {
    private Long id;

    @NotBlank(message = "Le nom de l'entreprise est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nom;

    @Size(max = 200, message = "L'adresse ne doit pas dépasser 200 caractères")
    private String adresse;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email doit être valide")
    @Size(max = 100, message = "L'email ne doit pas dépasser 100 caractères")
    private String email;

    @Size(max = 20, message = "Le téléphone ne doit pas dépasser 20 caractères")
    private String telephone;

    @Size(max = 500, message = "La description ne doit pas dépasser 500 caractères")
    private String description;

    private Boolean actif;

    private LocalDateTime dateCreation;

    private LocalDateTime dateModification;

    private List<Long> departementsIds;

    // Méthode pour convertir DTO vers Entité
    public Entreprise toEntity() {
        return Entreprise.builder()
                .id(this.id)
                .nom(this.nom)
                .adresse(this.adresse)
                .email(this.email)
                .telephone(this.telephone)
                .description(this.description)
                .actif(this.actif != null ? this.actif : true)
                .dateCreation(this.dateCreation)
                .dateModification(this.dateModification)
                .departements(new ArrayList<>())
                .build();
    }

    // Méthode pour convertir Entité vers DTO
    public static EntrepriseDTO fromEntity(Entreprise entreprise) {
        if (entreprise == null) {
            return null;
        }

        return EntrepriseDTO.builder()
                .id(entreprise.getId())
                .nom(entreprise.getNom())
                .adresse(entreprise.getAdresse())
                .email(entreprise.getEmail())
                .telephone(entreprise.getTelephone())
                .description(entreprise.getDescription())
                .actif(entreprise.getActif())
                .dateCreation(entreprise.getDateCreation())
                .dateModification(entreprise.getDateModification())
                .departementsIds(entreprise.getDepartements() != null ?
                        entreprise.getDepartements().stream()
                                .map(dept -> dept.getId())
                                .collect(Collectors.toList()) : null)
                .build();
    }

}
