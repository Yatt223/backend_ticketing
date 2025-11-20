package com.mohamedbakaryyattoura.backend_ticketing.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Comment;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Ticket;
import com.mohamedbakaryyattoura.backend_ticketing.entity.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)

public class CommentDTO {

    private Long id;

    @NotBlank(message = "Le contenu du commentaire est obligatoire")
    private String contenu;

    private Boolean interne;

    private LocalDateTime dateCreation;

    private LocalDateTime dateModification;

    @NotNull(message = "Le ticket est obligatoire")
    private Long ticketId;

    private String ticketReference;

    @NotNull(message = "L'auteur est obligatoire")
    private Long auteurId;

    private String auteurNom;

    // Méthode pour convertir DTO vers Entité
    public Comment toEntity() {
        Comment comment = Comment.builder()
                .id(this.id)
                .contenu(this.contenu)
                .interne(this.interne != null ? this.interne : false)
                .dateCreation(this.dateCreation)
                .dateModification(this.dateModification)
                .build();

        // Associer le ticket
        if (this.ticketId != null) {
            Ticket ticket = new Ticket();
            ticket.setId(this.ticketId);
            comment.setTicket(ticket);
        }

        // Associer l'auteur
        if (this.auteurId != null) {
            User auteur = new User();
            auteur.setId(this.auteurId);
            comment.setAuteur(auteur);
        }

        return comment;
    }

    // Méthode pour convertir Entité vers DTO
    public static CommentDTO fromEntity(Comment comment) {
        if (comment == null) {
            return null;
        }

        return CommentDTO.builder()
                .id(comment.getId())
                .contenu(comment.getContenu())
                .interne(comment.getInterne())
                .dateCreation(comment.getDateCreation())
                .dateModification(comment.getDateModification())
                .ticketId(comment.getTicket() != null ?
                        comment.getTicket().getId() : null)
                .ticketReference(comment.getTicket() != null ?
                        comment.getTicket().getReference() : null)
                .auteurId(comment.getAuteur() != null ?
                        comment.getAuteur().getId() : null)
                .auteurNom(comment.getAuteur() != null ?
                        comment.getAuteur().getNomComplet() : null)
                .build();
    }

}
