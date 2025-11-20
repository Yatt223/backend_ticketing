package com.mohamedbakaryyattoura.backend_ticketing.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mohamedbakaryyattoura.backend_ticketing.entity.*;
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

public class TicketDTO {

    private Long id;

    private String reference;

    @NotBlank(message = "Le titre du ticket est obligatoire")
    @Size(max = 200, message = "Le titre ne doit pas dépasser 200 caractères")
    private String titre;

    @NotBlank(message = "La description du ticket est obligatoire")
    private String description;

    @NotNull(message = "Le statut est obligatoire")
    private Status statut;

    @NotNull(message = "La priorité est obligatoire")
    private Priority priorite;

    private LocalDateTime dateCreation;

    private LocalDateTime dateModification;

    private LocalDateTime dateCloture;

    @NotNull(message = "La catégorie est obligatoire")
    private Long categorieId;

    private String categorieNom;

    @NotNull(message = "Le département est obligatoire")
    private Long departementId;

    private String departementNom;

    @NotNull(message = "Le créateur est obligatoire")
    private Long createurId;

    private String createurNom;

    private Long assigneAId;

    private String assigneANom;

    private List<Long> commentairesIds;

    private List<Long> notificationsIds;

    // Méthode pour convertir DTO vers Entité
    public Ticket toEntity() {
        Ticket ticket = Ticket.builder()
                .id(this.id)
                .reference(this.reference)
                .titre(this.titre)
                .description(this.description)
                .statut(this.statut)
                .priorite(this.priorite)
                .dateCreation(this.dateCreation)
                .dateModification(this.dateModification)
                .dateCloture(this.dateCloture)
                .commentaires(new ArrayList<>())
                .notifications(new ArrayList<>())
                .build();

        // Associer la catégorie
        if (this.categorieId != null) {
            Category category = new Category();
            category.setId(this.categorieId);
            ticket.setCategorie(category);
        }

        // Associer le département
        if (this.departementId != null) {
            Departement departement = new Departement();
            departement.setId(this.departementId);
            ticket.setDepartement(departement);
        }

        // Associer le créateur
        if (this.createurId != null) {
            User createur = new User();
            createur.setId(this.createurId);
            ticket.setCreateur(createur);
        }

        // Associer l'assigné (optionnel)
        if (this.assigneAId != null) {
            User assigne = new User();
            assigne.setId(this.assigneAId);
            ticket.setAssigneA(assigne);
        }

        return ticket;
    }

    // Méthode pour convertir Entité vers DTO
    public static TicketDTO fromEntity(Ticket ticket) {
        if (ticket == null) {
            return null;
        }

        return TicketDTO.builder()
                .id(ticket.getId())
                .reference(ticket.getReference())
                .titre(ticket.getTitre())
                .description(ticket.getDescription())
                .statut(ticket.getStatut())
                .priorite(ticket.getPriorite())
                .dateCreation(ticket.getDateCreation())
                .dateModification(ticket.getDateModification())
                .dateCloture(ticket.getDateCloture())
                .categorieId(ticket.getCategorie() != null ?
                        ticket.getCategorie().getId() : null)
                .categorieNom(ticket.getCategorie() != null ?
                        ticket.getCategorie().getNom() : null)
                .departementId(ticket.getDepartement() != null ?
                        ticket.getDepartement().getId() : null)
                .departementNom(ticket.getDepartement() != null ?
                        ticket.getDepartement().getNom() : null)
                .createurId(ticket.getCreateur() != null ?
                        ticket.getCreateur().getId() : null)
                .createurNom(ticket.getCreateur() != null ?
                        ticket.getCreateur().getNomComplet() : null)
                .assigneAId(ticket.getAssigneA() != null ?
                        ticket.getAssigneA().getId() : null)
                .assigneANom(ticket.getAssigneA() != null ?
                        ticket.getAssigneA().getNomComplet() : null)
                .commentairesIds(ticket.getCommentaires() != null ?
                        ticket.getCommentaires().stream()
                                .map(Comment::getId)
                                .collect(Collectors.toList()) : null)
                .notificationsIds(ticket.getNotifications() != null ?
                        ticket.getNotifications().stream()
                                .map(Notification::getId)
                                .collect(Collectors.toList()) : null)
                .build();
    }


}
