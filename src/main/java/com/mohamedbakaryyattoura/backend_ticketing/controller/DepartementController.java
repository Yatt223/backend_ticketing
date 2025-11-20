package com.mohamedbakaryyattoura.backend_ticketing.controller;

import com.mohamedbakaryyattoura.backend_ticketing.dto.DepartementDTO;
import com.mohamedbakaryyattoura.backend_ticketing.service.DepartementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departements")
@RequiredArgsConstructor
@Tag(name = "Départements", description = "API de gestion des départements")

public class DepartementController {

    private final DepartementService departementService;

    @PostMapping
    @Operation(summary = "Créer un département", description = "Crée un nouveau département")
    public ResponseEntity<DepartementDTO> create(@Valid @RequestBody DepartementDTO departementDTO) {
        DepartementDTO created = departementService.create(departementDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un département", description = "Met à jour un département existant")
    public ResponseEntity<DepartementDTO> update(@PathVariable Long id,
                                                 @Valid @RequestBody DepartementDTO departementDTO) {
        DepartementDTO updated = departementService.update(id, departementDTO);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un département", description = "Récupère un département par son ID")
    public ResponseEntity<DepartementDTO> findById(@PathVariable Long id) {
        DepartementDTO departement = departementService.findById(id);
        return ResponseEntity.ok(departement);
    }

    @GetMapping
    @Operation(summary = "Lister tous les départements", description = "Récupère la liste de tous les départements")
    public ResponseEntity<List<DepartementDTO>> findAll() {
        List<DepartementDTO> departements = departementService.findAll();
        return ResponseEntity.ok(departements);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un département", description = "Supprime un département par son ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        departementService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/entreprise/{entrepriseId}")
    @Operation(summary = "Départements par entreprise", description = "Récupère les départements d'une entreprise")
    public ResponseEntity<List<DepartementDTO>> findByEntrepriseId(@PathVariable Long entrepriseId) {
        List<DepartementDTO> departements = departementService.findByEntrepriseId(entrepriseId);
        return ResponseEntity.ok(departements);
    }

    @GetMapping("/entreprise/{entrepriseId}/actif/{actif}")
    @Operation(summary = "Départements actifs par entreprise", description = "Récupère les départements actifs/inactifs d'une entreprise")
    public ResponseEntity<List<DepartementDTO>> findByEntrepriseIdAndActif(@PathVariable Long entrepriseId,
                                                                           @PathVariable Boolean actif) {
        List<DepartementDTO> departements = departementService.findByEntrepriseIdAndActif(entrepriseId, actif);
        return ResponseEntity.ok(departements);
    }

    @GetMapping("/actif/{actif}")
    @Operation(summary = "Filtrer par statut", description = "Récupère les départements actifs ou inactifs")
    public ResponseEntity<List<DepartementDTO>> findByActif(@PathVariable Boolean actif) {
        List<DepartementDTO> departements = departementService.findByActif(actif);
        return ResponseEntity.ok(departements);
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher par nom", description = "Recherche des départements par nom (partiel)")
    public ResponseEntity<List<DepartementDTO>> searchByNom(@RequestParam String nom) {
        List<DepartementDTO> departements = departementService.findByNomContaining(nom);
        return ResponseEntity.ok(departements);
    }

    @GetMapping("/{id}/with-users")
    @Operation(summary = "Département avec utilisateurs", description = "Récupère un département avec ses utilisateurs")
    public ResponseEntity<DepartementDTO> findByIdWithUsers(@PathVariable Long id) {
        DepartementDTO departement = departementService.findByIdWithUsers(id);
        return ResponseEntity.ok(departement);
    }

    @GetMapping("/{id}/with-tickets")
    @Operation(summary = "Département avec tickets", description = "Récupère un département avec ses tickets")
    public ResponseEntity<DepartementDTO> findByIdWithTickets(@PathVariable Long id) {
        DepartementDTO departement = departementService.findByIdWithTickets(id);
        return ResponseEntity.ok(departement);
    }

    @GetMapping("/count/entreprise/{entrepriseId}")
    @Operation(summary = "Compter par entreprise", description = "Compte les départements d'une entreprise")
    public ResponseEntity<Long> countByEntrepriseId(@PathVariable Long entrepriseId) {
        long count = departementService.countByEntrepriseId(entrepriseId);
        return ResponseEntity.ok(count);
    }

}
