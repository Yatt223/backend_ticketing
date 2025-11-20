package com.mohamedbakaryyattoura.backend_ticketing.repository;

import com.mohamedbakaryyattoura.backend_ticketing.entity.Notification;
import com.mohamedbakaryyattoura.backend_ticketing.entity.TypeNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    // Rechercher les notifications d'un destinataire
    List<Notification> findByDestinataireId(Long destinataireId);

    // Rechercher les notifications non lues d'un destinataire
    List<Notification> findByDestinataireIdAndLue(Long destinataireId, Boolean lue);

    // Rechercher les notifications d'un ticket
    List<Notification> findByTicketId(Long ticketId);

    // Rechercher par type de notification
    List<Notification> findByType(TypeNotification type);

    // Rechercher les notifications d'un destinataire triées par date
    List<Notification> findByDestinataireIdOrderByDateCreationDesc(Long destinataireId);

    // Rechercher les notifications non lues triées par date
    @Query("SELECT n FROM Notification n WHERE n.destinataire.id = :destinataireId " +
            "AND n.lue = false ORDER BY n.dateCreation DESC")
    List<Notification> findUnreadNotificationsByDestinataire(@Param("destinataireId") Long destinataireId);

    // Rechercher notification avec détails
    @Query("SELECT n FROM Notification n JOIN FETCH n.ticket JOIN FETCH n.destinataire WHERE n.id = :id")
    Optional<Notification> findByIdWithDetails(@Param("id") Long id);

    // Compter les notifications non lues d'un destinataire
    long countByDestinataireIdAndLue(Long destinataireId, Boolean lue);

    // Compter les notifications d'un ticket
    long countByTicketId(Long ticketId);

    // Marquer toutes les notifications d'un destinataire comme lues
    @Modifying
    @Query("UPDATE Notification n SET n.lue = true, n.dateLecture = :dateLecture " +
            "WHERE n.destinataire.id = :destinataireId AND n.lue = false")
    void markAllAsReadByDestinataire(@Param("destinataireId") Long destinataireId,
                                     @Param("dateLecture") LocalDateTime dateLecture);

    // Marquer une notification comme lue
    @Modifying
    @Query("UPDATE Notification n SET n.lue = true, n.dateLecture = :dateLecture WHERE n.id = :id")
    void markAsRead(@Param("id") Long id, @Param("dateLecture") LocalDateTime dateLecture);

    // Rechercher les notifications créées dans une période
    List<Notification> findByDateCreationBetween(LocalDateTime debut, LocalDateTime fin);

    // Supprimer les notifications anciennes déjà lues
    @Modifying
    @Query("DELETE FROM Notification n WHERE n.lue = true AND n.dateLecture < :dateLimit")
    void deleteOldReadNotifications(@Param("dateLimit") LocalDateTime dateLimit);

    // Rechercher les dernières notifications d'un destinataire
    @Query("SELECT n FROM Notification n WHERE n.destinataire.id = :destinataireId " +
            "ORDER BY n.dateCreation DESC")
    List<Notification> findLatestNotificationsByDestinataire(@Param("destinataireId") Long destinataireId);

}
