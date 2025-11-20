package com.mohamedbakaryyattoura.backend_ticketing.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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

public class CategoryDTO {

    private Long id;

    @NotBlank(message = "Le nom de la catégorie est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nom;

    @Size(max = 500, message = "La description ne doit pas dépasser 500 caractères")
    private String description;

    @Pattern(regexp = "^#[0-9A-Fa-f]{6}$", message = "La couleur doit être au format hexadécimal (#RRGGBB)")
    private String couleur;

    private Boolean actif;

    private LocalDateTime dateCreation;

    private LocalDateTime dateModification;

    private List<Long> ticketsIds;

    // Méthode pour convertir DTO vers Entité
    public Category toEntity() {
        return Category.builder()
                .id(this.id)
                .nom(this.nom)
                .description(this.description)
                .couleur(this.couleur)
                .actif(this.actif != null ? this.actif : true)
                .dateCreation(this.dateCreation)
                .dateModification(this.dateModification)
                .tickets(new ArrayList<>())
                .build();
    }

    // Méthode pour convertir Entité vers DTO
    public static CategoryDTO fromEntity(Category category) {
        if (category == null) {
            return null;
        }

        return CategoryDTO.builder()
                .id(category.getId())
                .nom(category.getNom())
                .description(category.getDescription())
                .couleur(category.getCouleur())
                .actif(category.getActif())
                .dateCreation(category.getDateCreation())
                .dateModification(category.getDateModification())
                .ticketsIds(category.getTickets() != null ?
                        category.getTickets().stream()
                                .map(ticket -> ticket.getId())
                                .collect(Collectors.toList()) : null)
                .build();
    }


}
