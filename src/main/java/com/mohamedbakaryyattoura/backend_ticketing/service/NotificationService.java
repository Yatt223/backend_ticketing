package com.mohamedbakaryyattoura.backend_ticketing.service;

import com.mohamedbakaryyattoura.backend_ticketing.dto.NotificationDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.*;

import java.util.List;

public interface NotificationService {
    NotificationDTO create(NotificationDTO notificationDTO);

    NotificationDTO update(Long id, NotificationDTO notificationDTO);

    NotificationDTO findById(Long id);

    List<NotificationDTO> findAll();

    void delete(Long id);

    List<NotificationDTO> findByDestinataireId(Long destinataireId);

    List<NotificationDTO> findUnreadNotificationsByDestinataire(Long destinataireId);

    List<NotificationDTO> findByTicketId(Long ticketId);

    NotificationDTO markAsRead(Long id);

    void markAllAsReadByDestinataire(Long destinataireId);

    long countUnreadByDestinataire(Long destinataireId);

    // Méthodes métier pour créer des notifications
    void creerNotificationPourDepartement(Ticket ticket, TypeNotification type, String titre, String message);

    void notifierAssignation(Ticket ticket, User assigneA);

    void notifierChangementStatut(Ticket ticket, Status ancienStatut);

    void notifierCloture(Ticket ticket);

    void notifierNouveauCommentaire(Ticket ticket, User auteur, Comment comment);
}
