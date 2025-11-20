package com.mohamedbakaryyattoura.backend_ticketing.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Departement;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Role;
import com.mohamedbakaryyattoura.backend_ticketing.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)

public class UserDTO {

    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 50, message = "Le prénom ne doit pas dépasser 50 caractères")
    private String prenom;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email doit être valide")
    @Size(max = 100, message = "L'email ne doit pas dépasser 100 caractères")
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 6, message = "Le mot de passe doit contenir au moins 6 caractères")
    private String motDePasse;

    @Size(max = 20, message = "Le téléphone ne doit pas dépasser 20 caractères")
    private String telephone;

    @NotNull(message = "Le rôle est obligatoire")
    private Role role;

    private Boolean actif;

    private LocalDateTime dateCreation;

    private LocalDateTime dateModification;

    @NotNull(message = "Le département est obligatoire")
    private Long departementId;

    private String departementNom;

    private String nomComplet;

    // Méthode pour convertir DTO vers Entité
    public User toEntity() {
        User user = User.builder()
                .id(this.id)
                .nom(this.nom)
                .prenom(this.prenom)
                .email(this.email)
                .motDePasse(this.motDePasse)
                .telephone(this.telephone)
                .role(this.role)
                .actif(this.actif != null ? this.actif : true)
                .dateCreation(this.dateCreation)
                .dateModification(this.dateModification)
                .ticketsCress(new ArrayList<>())
                .ticketsAssignes(new ArrayList<>())
                .commentaires(new ArrayList<>())
                .build();

        // Associer le département si l'ID est fourni
        if (this.departementId != null) {
            Departement departement = new Departement();
            departement.setId(this.departementId);
            user.setDepartement(departement);
        }

        return user;
    }

    // Méthode pour convertir Entité vers DTO
    public static UserDTO fromEntity(User user) {
        if (user == null) {
            return null;
        }

        return UserDTO.builder()
                .id(user.getId())
                .nom(user.getNom())
                .prenom(user.getPrenom())
                .email(user.getEmail())
                .telephone(user.getTelephone())
                .role(user.getRole())
                .actif(user.getActif())
                .dateCreation(user.getDateCreation())
                .dateModification(user.getDateModification())
                .departementId(user.getDepartement() != null ?
                        user.getDepartement().getId() : null)
                .departementNom(user.getDepartement() != null ?
                        user.getDepartement().getNom() : null)
                .nomComplet(user.getNomComplet())
                .build();
    }


}
