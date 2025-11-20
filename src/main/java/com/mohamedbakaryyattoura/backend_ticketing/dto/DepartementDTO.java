package com.mohamedbakaryyattoura.backend_ticketing.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Departement;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Entreprise;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

public class DepartementDTO {
    private Long id;

    @NotBlank(message = "Le nom du département est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nom;

    @Size(max = 500, message = "La description ne doit pas dépasser 500 caractères")
    private String description;

    private Boolean actif;

    private LocalDateTime dateCreation;

    private LocalDateTime dateModification;

    @NotNull(message = "L'entreprise est obligatoire")
    private Long entrepriseId;

    private String entrepriseNom;

    private List<Long> usersIds;

    private List<Long> ticketsIds;

    // Méthode pour convertir DTO vers Entité
    public Departement toEntity() {
        Departement departement = Departement.builder()
                .id(this.id)
                .nom(this.nom)
                .description(this.description)
                .actif(this.actif != null ? this.actif : true)
                .dateCreation(this.dateCreation)
                .dateModification(this.dateModification)
                .users(new ArrayList<>())
                .tickets(new ArrayList<>())
                .build();

        // Associer l'entreprise si l'ID est fourni
        if (this.entrepriseId != null) {
            Entreprise entreprise = new Entreprise();
            entreprise.setId(this.entrepriseId);
            departement.setEntreprise(entreprise);
        }

        return departement;
    }

    // Méthode pour convertir Entité vers DTO
    public static DepartementDTO fromEntity(Departement departement) {
        if (departement == null) {
            return null;
        }

        return DepartementDTO.builder()
                .id(departement.getId())
                .nom(departement.getNom())
                .description(departement.getDescription())
                .actif(departement.getActif())
                .dateCreation(departement.getDateCreation())
                .dateModification(departement.getDateModification())
                .entrepriseId(departement.getEntreprise() != null ?
                        departement.getEntreprise().getId() : null)
                .entrepriseNom(departement.getEntreprise() != null ?
                        departement.getEntreprise().getNom() : null)
                .usersIds(departement.getUsers() != null ?
                        departement.getUsers().stream()
                                .map(user -> user.getId())
                                .collect(Collectors.toList()) : null)
                .ticketsIds(departement.getTickets() != null ?
                        departement.getTickets().stream()
                                .map(ticket -> ticket.getId())
                                .collect(Collectors.toList()) : null)
                .build();
    }

}
