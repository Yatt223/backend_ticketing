package com.mohamedbakaryyattoura.backend_ticketing.service.serviceImpl;

import com.mohamedbakaryyattoura.backend_ticketing.dto.NotificationDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.*;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceNotFoundException;
import com.mohamedbakaryyattoura.backend_ticketing.repository.NotificationRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.TicketRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.UserRepository;
import com.mohamedbakaryyattoura.backend_ticketing.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional

public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository notificationRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public NotificationDTO create(NotificationDTO notificationDTO) {
        log.info("Création d'une nouvelle notification");

        Ticket ticket = ticketRepository.findById(notificationDTO.getTicketId())
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", "id", notificationDTO.getTicketId()));

        User destinataire = userRepository.findById(notificationDTO.getDestinataireId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", notificationDTO.getDestinataireId()));

        Notification notification = notificationDTO.toEntity();
        notification.setTicket(ticket);
        notification.setDestinataire(destinataire);

        Notification savedNotification = notificationRepository.save(notification);

        // Envoyer la notification via WebSocket
        envoyerNotificationWebSocket(savedNotification);

        log.info("Notification créée avec succès avec l'ID: {}", savedNotification.getId());
        return NotificationDTO.fromEntity(savedNotification);
    }

    @Override
    public NotificationDTO update(Long id, NotificationDTO notificationDTO) {
        log.info("Mise à jour de la notification avec l'ID: {}", id);

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", id));

        notification.setTitre(notificationDTO.getTitre());
        notification.setMessage(notificationDTO.getMessage());
        notification.setType(notificationDTO.getType());

        Notification updatedNotification = notificationRepository.save(notification);

        log.info("Notification mise à jour avec succès: {}", updatedNotification.getId());
        return NotificationDTO.fromEntity(updatedNotification);
    }

    @Override
    @Transactional(readOnly = true)
    public NotificationDTO findById(Long id) {
        log.info("Recherche de la notification avec l'ID: {}", id);

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", id));

        return NotificationDTO.fromEntity(notification);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationDTO> findAll() {
        log.info("Récupération de toutes les notifications");

        return notificationRepository.findAll().stream()
                .map(NotificationDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        log.info("Suppression de la notification avec l'ID: {}", id);

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", id));

        notificationRepository.delete(notification);
        log.info("Notification supprimée avec succès: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationDTO> findByDestinataireId(Long destinataireId) {
        log.info("Recherche des notifications du destinataire: {}", destinataireId);

        return notificationRepository.findByDestinataireIdOrderByDateCreationDesc(destinataireId).stream()
                .map(NotificationDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationDTO> findUnreadNotificationsByDestinataire(Long destinataireId) {
        log.info("Recherche des notifications non lues du destinataire: {}", destinataireId);

        return notificationRepository.findUnreadNotificationsByDestinataire(destinataireId).stream()
                .map(NotificationDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationDTO> findByTicketId(Long ticketId) {
        log.info("Recherche des notifications du ticket: {}", ticketId);

        return notificationRepository.findByTicketId(ticketId).stream()
                .map(NotificationDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public NotificationDTO markAsRead(Long id) {
        log.info("Marquage de la notification {} comme lue", id);

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", id));

        notification.marquerCommeLue();
        Notification updatedNotification = notificationRepository.save(notification);

        log.info("Notification marquée comme lue: {}", id);
        return NotificationDTO.fromEntity(updatedNotification);
    }

    @Override
    public void markAllAsReadByDestinataire(Long destinataireId) {
        log.info("Marquage de toutes les notifications du destinataire {} comme lues", destinataireId);

        notificationRepository.markAllAsReadByDestinataire(destinataireId, LocalDateTime.now());
        log.info("Toutes les notifications du destinataire {} marquées comme lues", destinataireId);
    }

    @Override
    @Transactional(readOnly = true)
    public long countUnreadByDestinataire(Long destinataireId) {
        return notificationRepository.countByDestinataireIdAndLue(destinataireId, false);
    }

    @Override
    public void creerNotificationPourDepartement(Ticket ticket, TypeNotification type, String titre, String message) {
        log.info("Création de notifications pour le département du ticket: {}", ticket.getId());

        // Notifier les managers du département
        List<User> managers = userRepository.findManagersByDepartement(ticket.getDepartement().getId());

        for (User manager : managers) {
            Notification notification = Notification.builder()
                    .titre(titre)
                    .message(message)
                    .type(type)
                    .ticket(ticket)
                    .destinataire(manager)
                    .lue(false)
                    .build();

            Notification savedNotification = notificationRepository.save(notification);
            envoyerNotificationWebSocket(savedNotification);
        }
    }

    @Override
    public void notifierAssignation(Ticket ticket, User assigneA) {
        log.info("Création d'une notification d'assignation pour le ticket: {}", ticket.getId());

        String titre = "Ticket assigné";
        String message = String.format("Le ticket '%s' vous a été assigné", ticket.getTitre());

        Notification notification = Notification.builder()
                .titre(titre)
                .message(message)
                .type(TypeNotification.ASSIGNATION_TICKET)
                .ticket(ticket)
                .destinataire(assigneA)
                .lue(false)
                .build();

        Notification savedNotification = notificationRepository.save(notification);
        envoyerNotificationWebSocket(savedNotification);
    }

    @Override
    public void notifierChangementStatut(Ticket ticket, Status ancienStatut) {
        log.info("Création d'une notification de changement de statut pour le ticket: {}", ticket.getId());

        String titre = "Changement de statut";
        String message = String.format("Le ticket '%s' est passé de %s à %s",
                ticket.getTitre(), ancienStatut.getLibelle(), ticket.getStatut().getLibelle());

        // Notifier le créateur
        creerEtEnvoyerNotification(ticket, ticket.getCreateur(), TypeNotification.CHANGEMENT_STATUT, titre, message);

        // Notifier l'assigné si différent du créateur
        if (ticket.getAssigneA() != null && !ticket.getAssigneA().equals(ticket.getCreateur())) {
            creerEtEnvoyerNotification(ticket, ticket.getAssigneA(), TypeNotification.CHANGEMENT_STATUT, titre, message);
        }
    }

    @Override
    public void notifierCloture(Ticket ticket) {
        log.info("Création d'une notification de clôture pour le ticket: {}", ticket.getId());

        String titre = "Ticket clôturé";
        String message = String.format("Le ticket '%s' a été clôturé", ticket.getTitre());

        // Notifier le créateur
        creerEtEnvoyerNotification(ticket, ticket.getCreateur(), TypeNotification.CLOTURE_TICKET, titre, message);

        // Notifier l'assigné si différent du créateur
        if (ticket.getAssigneA() != null && !ticket.getAssigneA().equals(ticket.getCreateur())) {
            creerEtEnvoyerNotification(ticket, ticket.getAssigneA(), TypeNotification.CLOTURE_TICKET, titre, message);
        }
    }

    @Override
    public void notifierNouveauCommentaire(Ticket ticket, User auteur, Comment comment) {
        log.info("Création d'une notification de nouveau commentaire pour le ticket: {}", ticket.getId());

        String titre = "Nouveau commentaire";
        String message = String.format("%s a ajouté un commentaire sur le ticket '%s'",
                auteur.getNomComplet(), ticket.getTitre());

        // Notifier le créateur si différent de l'auteur du commentaire
        if (!ticket.getCreateur().equals(auteur)) {
            creerEtEnvoyerNotification(ticket, ticket.getCreateur(), TypeNotification.NOUVEAU_COMMENTAIRE, titre, message);
        }

        // Notifier l'assigné si différent de l'auteur du commentaire
        if (ticket.getAssigneA() != null && !ticket.getAssigneA().equals(auteur)) {
            creerEtEnvoyerNotification(ticket, ticket.getAssigneA(), TypeNotification.NOUVEAU_COMMENTAIRE, titre, message);
        }
    }

    /**
     * Méthode utilitaire pour créer et envoyer une notification
     */
    private void creerEtEnvoyerNotification(Ticket ticket, User destinataire, TypeNotification type, String titre, String message) {
        Notification notification = Notification.builder()
                .titre(titre)
                .message(message)
                .type(type)
                .ticket(ticket)
                .destinataire(destinataire)
                .lue(false)
                .build();

        Notification savedNotification = notificationRepository.save(notification);
        envoyerNotificationWebSocket(savedNotification);
    }

    /**
     * Envoie une notification via WebSocket
     */
    private void envoyerNotificationWebSocket(Notification notification) {
        try {
            NotificationDTO notificationDTO = NotificationDTO.fromEntity(notification);
            String destination = "/topic/notifications/" + notification.getDestinataire().getId();
            messagingTemplate.convertAndSend(destination, notificationDTO);
            log.info("Notification envoyée via WebSocket à: {}", destination);
        } catch (Exception e) {
            log.error("Erreur lors de l'envoi de la notification via WebSocket", e);
}
    }

}
