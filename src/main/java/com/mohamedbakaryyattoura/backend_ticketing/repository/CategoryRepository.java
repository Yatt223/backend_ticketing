package com.mohamedbakaryyattoura.backend_ticketing.repository;

import com.mohamedbakaryyattoura.backend_ticketing.entity.Category;
import lombok.extern.java.Log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Recherche par nom
    Optional<Category> findByNom(String nom);

    // Vérifier si un nom existe
    boolean existsByNom(String nom);

    // Rechercher les catégories actives
    List<Category> findByActif(Boolean actif);

    // Rechercher par nom (contient) - insensible à la casse
    @Query("SELECT c FROM Category c WHERE LOWER(c.nom) LIKE LOWER(CONCAT('%', :nom, '%'))")
    List<Category> findByNomContaining(@Param("nom") String nom);

    // Rechercher catégorie avec tickets
    @Query("SELECT DISTINCT c FROM Category c LEFT JOIN FETCH c.tickets WHERE c.id = :id")
    Optional<Category> findByIdWithTickets(@Param("id") Long id);

    // Compter les tickets par catégorie
    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.categorie.id = :categorieId")
    long countTicketsByCategorieId(@Param("categorieId") Long categorieId);

    // Rechercher toutes les catégories triées par nom
    List<Category> findAllByOrderByNomAsc();

}
