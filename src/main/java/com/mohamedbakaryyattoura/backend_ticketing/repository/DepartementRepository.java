package com.mohamedbakaryyattoura.backend_ticketing.repository;

import com.mohamedbakaryyattoura.backend_ticketing.entity.Departement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DepartementRepository extends JpaRepository<Departement,Long> {
    // Recherche par nom
    Optional<Departement> findByNom(String nom);

    // Rechercher les départements d'une entreprise
    List<Departement> findByEntrepriseId(Long entrepriseId);

    // Rechercher les départements actifs d'une entreprise
    List<Departement> findByEntrepriseIdAndActif(Long entrepriseId, Boolean actif);

    // Rechercher les départements actifs
    List<Departement> findByActif(Boolean actif);

    // Rechercher par nom (contient) - insensible à la casse
    @Query("SELECT d FROM Departement d WHERE LOWER(d.nom) LIKE LOWER(CONCAT('%', :nom, '%'))")
    List<Departement> findByNomContaining(@Param("nom") String nom);

    // Rechercher département avec ses utilisateurs
    @Query("SELECT DISTINCT d FROM Departement d LEFT JOIN FETCH d.users WHERE d.id = :id")
    Optional<Departement> findByIdWithUsers(@Param("id") Long id);

    // Rechercher département avec ses tickets
    @Query("SELECT DISTINCT d FROM Departement d LEFT JOIN FETCH d.tickets WHERE d.id = :id")
    Optional<Departement> findByIdWithTickets(@Param("id") Long id);

    // Rechercher département avec entreprise
    @Query("SELECT d FROM Departement d JOIN FETCH d.entreprise WHERE d.id = :id")
    Optional<Departement> findByIdWithEntreprise(@Param("id") Long id);

    // Compter les départements par entreprise
    long countByEntrepriseId(Long entrepriseId);

    // Vérifier si un département existe pour une entreprise
    boolean existsByNomAndEntrepriseId(String nom, Long entrepriseId);

}
