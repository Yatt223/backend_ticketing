package com.mohamedbakaryyattoura.backend_ticketing.repository;

import com.mohamedbakaryyattoura.backend_ticketing.entity.Entreprise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
    // Recherche par email
    Optional<Entreprise> findByEmail(String email);

    // Vérifier si un email existe
    boolean existsByEmail(String email);

    // Recherche par nom
    Optional<Entreprise> findByNom(String nom);

    // Rechercher les entreprises actives
    List<Entreprise> findByActif(Boolean actif);

    // Rechercher par nom (contient) - insensible à la casse
    @Query("SELECT e FROM Entreprise e WHERE LOWER(e.nom) LIKE LOWER(CONCAT('%', :nom, '%'))")
    List<Entreprise> findByNomContaining(@Param("nom") String nom);

    // Rechercher entreprises avec leurs départements
    @Query("SELECT DISTINCT e FROM Entreprise e LEFT JOIN FETCH e.departements WHERE e.id = :id")
    Optional<Entreprise> findByIdWithDepartements(@Param("id") Long id);

    // Compter les entreprises actives
    long countByActif(Boolean actif);
}
