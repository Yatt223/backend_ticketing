package com.mohamedbakaryyattoura.backend_ticketing.controller;

import com.mohamedbakaryyattoura.backend_ticketing.dto.NotificationDTO;
import com.mohamedbakaryyattoura.backend_ticketing.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
@Tag(name = "Notifications", description = "API de gestion des notifications")

public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    @Operation(summary = "Créer une notification", description = "Crée une nouvelle notification")
    public ResponseEntity<NotificationDTO> create(@Valid @RequestBody NotificationDTO notificationDTO) {
        NotificationDTO created = notificationService.create(notificationDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une notification", description = "Met à jour une notification existante")
    public ResponseEntity<NotificationDTO> update(@PathVariable Long id,
                                                  @Valid @RequestBody NotificationDTO notificationDTO) {
        NotificationDTO updated = notificationService.update(id, notificationDTO);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une notification", description = "Récupère une notification par son ID")
    public ResponseEntity<NotificationDTO> findById(@PathVariable Long id) {
        NotificationDTO notification = notificationService.findById(id);
        return ResponseEntity.ok(notification);
    }

    @GetMapping
    @Operation(summary = "Lister toutes les notifications", description = "Récupère la liste de toutes les notifications")
    public ResponseEntity<List<NotificationDTO>> findAll() {
        List<NotificationDTO> notifications = notificationService.findAll();
        return ResponseEntity.ok(notifications);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une notification", description = "Supprime une notification par son ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        notificationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/destinataire/{destinataireId}")
    @Operation(summary = "Notifications par destinataire", description = "Récupère les notifications d'un destinataire")
    public ResponseEntity<List<NotificationDTO>> findByDestinataireId(@PathVariable Long destinataireId) {
        List<NotificationDTO> notifications = notificationService.findByDestinataireId(destinataireId);
        return ResponseEntity.ok(notifications);
    }

    @GetMapping("/destinataire/{destinataireId}/unread")
    @Operation(summary = "Notifications non lues", description = "Récupère les notifications non lues d'un destinataire")
    public ResponseEntity<List<NotificationDTO>> findUnreadNotificationsByDestinataire(@PathVariable Long destinataireId) {
        List<NotificationDTO> notifications = notificationService.findUnreadNotificationsByDestinataire(destinataireId);
        return ResponseEntity.ok(notifications);
    }

    @GetMapping("/ticket/{ticketId}")
    @Operation(summary = "Notifications par ticket", description = "Récupère les notifications d'un ticket")
    public ResponseEntity<List<NotificationDTO>> findByTicketId(@PathVariable Long ticketId) {
        List<NotificationDTO> notifications = notificationService.findByTicketId(ticketId);
        return ResponseEntity.ok(notifications);
    }

    @PatchMapping("/{id}/read")
    @Operation(summary = "Marquer comme lue", description = "Marque une notification comme lue")
    public ResponseEntity<NotificationDTO> markAsRead(@PathVariable Long id) {
        NotificationDTO notification = notificationService.markAsRead(id);
        return ResponseEntity.ok(notification);
    }

    @PatchMapping("/destinataire/{destinataireId}/read-all")
    @Operation(summary = "Tout marquer comme lu", description = "Marque toutes les notifications d'un destinataire comme lues")
    public ResponseEntity<Void> markAllAsReadByDestinataire(@PathVariable Long destinataireId) {
        notificationService.markAllAsReadByDestinataire(destinataireId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count/destinataire/{destinataireId}/unread")
    @Operation(summary = "Compter non lues", description = "Compte les notifications non lues d'un destinataire")
    public ResponseEntity<Long> countUnreadByDestinataire(@PathVariable Long destinataireId) {
        long count = notificationService.countUnreadByDestinataire(destinataireId);
        return ResponseEntity.ok(count);
    }

}
