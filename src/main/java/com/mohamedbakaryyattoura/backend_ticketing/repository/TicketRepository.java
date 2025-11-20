package com.mohamedbakaryyattoura.backend_ticketing.repository;

import com.mohamedbakaryyattoura.backend_ticketing.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    Optional<Ticket> findByReference(String reference);

    List<Ticket> findByStatut(Status statut);

    List<Ticket> findByPriorite(Priority priorite);

    List<Ticket> findByDepartementId(Long departementId);

    List<Ticket> findByCategorieId(Long categorieId);

    List<Ticket> findByCreateurId(Long createurId);

    List<Ticket> findByAssigneAId(Long assigneAId);

    List<Ticket> findByDepartementIdAndStatut(Long departementId, Status statut);

    @Query("SELECT t FROM Ticket t WHERE t.departement.id = :departementId AND t.statut <> 'FERME'")
    List<Ticket> findOpenTicketsByDepartement(@Param("departementId") Long departementId);

    @Query("SELECT t FROM Ticket t JOIN FETCH t.categorie JOIN FETCH t.departement WHERE t.id = :id")
    Optional<Ticket> findByIdWithDetails(@Param("id") Long id);

    @Query("SELECT t FROM Ticket t LEFT JOIN FETCH t.commentaires WHERE t.id = :id")
    Optional<Ticket> findByIdWithCommentaires(@Param("id") Long id);

    @Query("SELECT t FROM Ticket t WHERE LOWER(t.titre) LIKE LOWER(CONCAT('%', :search, '%')) " +
            "OR LOWER(t.description) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<Ticket> searchByTitreOrDescription(@Param("search") String search);

    // 🔥 Ajouts nécessaires pour ton service
    long countByStatut(Status statut);

    long countByDepartementId(Long departementId);

    long countByDepartementIdAndAssigneAIsNull(Long departementId);

    List<Ticket> findByPrioriteAndStatut(Priority priorite, Status statut);
}
