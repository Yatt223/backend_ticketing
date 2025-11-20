package com.mohamedbakaryyattoura.backend_ticketing.repository;

import com.mohamedbakaryyattoura.backend_ticketing.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByDepartementId(Long departementId);

    List<User> findByDepartementIdAndActif(Long departementId, Boolean actif);

    List<User> findByRole(Role role);

    List<User> findByRoleAndDepartementId(Role role, Long departementId);

    List<User> findByActif(Boolean actif);

    @Query("SELECT u FROM User u WHERE LOWER(u.nom) LIKE LOWER(CONCAT('%', :search, '%')) " +
            "OR LOWER(u.prenom) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<User> searchByNomOrPrenom(@Param("search") String search);

    @Query("SELECT u FROM User u JOIN FETCH u.departement WHERE u.id = :id")
    Optional<User> findByIdWithDepartement(@Param("id") Long id);

    @Query("SELECT DISTINCT u FROM User u LEFT JOIN FETCH u.ticketsCress WHERE u.id = :id")
    Optional<User> findByIdWithTicketsCrees(@Param("id") Long id);

    @Query("SELECT DISTINCT u FROM User u LEFT JOIN FETCH u.ticketsAssignes WHERE u.id = :id")
    Optional<User> findByIdWithTicketsAssignes(@Param("id") Long id);

    long countByDepartementId(Long departementId);

    long countByRole(Role role);

    @Query("SELECT u FROM User u WHERE u.departement.id = :departementId AND u.role = 'MANAGER' AND u.actif = true")
    List<User> findManagersByDepartement(@Param("departementId") Long departementId);

    //long countByDepartementIdAndAssigneAIsNull(Long departementId);
}
