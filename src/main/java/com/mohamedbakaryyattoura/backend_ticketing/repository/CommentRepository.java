package com.mohamedbakaryyattoura.backend_ticketing.repository;

import com.mohamedbakaryyattoura.backend_ticketing.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface CommentRepository extends JpaRepository<Comment,Long> {
    // Rechercher les commentaires d'un ticket
    List<Comment> findByTicketId(Long ticketId);

    // Rechercher les commentaires d'un ticket triés par date
    List<Comment> findByTicketIdOrderByDateCreationAsc(Long ticketId);

    // Rechercher les commentaires d'un auteur
    List<Comment> findByAuteurId(Long auteurId);

    // Rechercher les commentaires internes d'un ticket
    List<Comment> findByTicketIdAndInterne(Long ticketId, Boolean interne);

    // Rechercher les commentaires publics d'un ticket
    @Query("SELECT c FROM Comment c WHERE c.ticket.id = :ticketId AND c.interne = false ORDER BY c.dateCreation ASC")
    List<Comment> findPublicCommentsByTicket(@Param("ticketId") Long ticketId);

    // Rechercher commentaire avec ticket et auteur
    @Query("SELECT c FROM Comment c JOIN FETCH c.ticket JOIN FETCH c.auteur WHERE c.id = :id")
    Optional<Comment> findByIdWithDetails(@Param("id") Long id);

    // Rechercher les commentaires créés dans une période
    List<Comment> findByDateCreationBetween(LocalDateTime debut, LocalDateTime fin);

    // Compter les commentaires d'un ticket
    long countByTicketId(Long ticketId);

    // Compter les commentaires d'un auteur
    long countByAuteurId(Long auteurId);

    // Rechercher les derniers commentaires d'un ticket
    @Query("SELECT c FROM Comment c WHERE c.ticket.id = :ticketId ORDER BY c.dateCreation DESC")
    List<Comment> findLatestCommentsByTicket(@Param("ticketId") Long ticketId);

    // Supprimer tous les commentaires d'un ticket
    void deleteByTicketId(Long ticketId);


}
