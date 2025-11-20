package com.mohamedbakaryyattoura.backend_ticketing.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Notification;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Ticket;
import com.mohamedbakaryyattoura.backend_ticketing.entity.TypeNotification;
import com.mohamedbakaryyattoura.backend_ticketing.entity.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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

public class NotificationDTO {

    private Long id;

    @NotBlank(message = "Le titre de la notification est obligatoire")
    @Size(max = 200, message = "Le titre ne doit pas dépasser 200 caractères")
    private String titre;

    @NotBlank(message = "Le message est obligatoire")
    private String message;

    @NotNull(message = "Le type de notification est obligatoire")
    private TypeNotification type;

    private Boolean lue;

    private LocalDateTime dateCreation;

    private LocalDateTime dateLecture;

    @NotNull(message = "Le ticket est obligatoire")
    private Long ticketId;

    private String ticketReference;

    @NotNull(message = "Le destinataire est obligatoire")
    private Long destinataireId;

    private String destinataireNom;

    // Méthode pour convertir DTO vers Entité
    public Notification toEntity() {
        Notification notification = Notification.builder()
                .id(this.id)
                .titre(this.titre)
                .message(this.message)
                .type(this.type)
                .lue(this.lue != null ? this.lue : false)
                .dateCreation(this.dateCreation)
                .dateLecture(this.dateLecture)
                .build();

        // Associer le ticket
        if (this.ticketId != null) {
            Ticket ticket = new Ticket();
            ticket.setId(this.ticketId);
            notification.setTicket(ticket);
        }

        // Associer le destinataire
        if (this.destinataireId != null) {
            User destinataire = new User();
            destinataire.setId(this.destinataireId);
            notification.setDestinataire(destinataire);
        }

        return notification;
    }

    // Méthode pour convertir Entité vers DTO
    public static NotificationDTO fromEntity(Notification notification) {
        if (notification == null) {
            return null;
        }

        return NotificationDTO.builder()
                .id(notification.getId())
                .titre(notification.getTitre())
                .message(notification.getMessage())
                .type(notification.getType())
                .lue(notification.getLue())
                .dateCreation(notification.getDateCreation())
                .dateLecture(notification.getDateLecture())
                .ticketId(notification.getTicket() != null ?
                        notification.getTicket().getId() : null)
                .ticketReference(notification.getTicket() != null ?
                        notification.getTicket().getReference() : null)
                .destinataireId(notification.getDestinataire() != null ?
                        notification.getDestinataire().getId() : null)
                .destinataireNom(notification.getDestinataire() != null ?
                        notification.getDestinataire().getNomComplet() : null)
                .build();
    }


}
