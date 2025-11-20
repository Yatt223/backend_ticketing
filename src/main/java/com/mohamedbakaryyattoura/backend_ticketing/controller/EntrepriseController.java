package com.mohamedbakaryyattoura.backend_ticketing.controller;

import com.mohamedbakaryyattoura.backend_ticketing.dto.EntrepriseDTO;
import com.mohamedbakaryyattoura.backend_ticketing.service.EntrepriseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entreprises")
@RequiredArgsConstructor
@Tag(name = "Entreprises", description = "API de gestion des entreprises")

public class EntrepriseController {
    private final EntrepriseService entrepriseService;

    @PostMapping
    @Operation(summary = "Créer une entreprise", description = "Crée une nouvelle entreprise")
    public ResponseEntity<EntrepriseDTO> create(@Valid @RequestBody EntrepriseDTO entrepriseDTO) {
        EntrepriseDTO created = entrepriseService.create(entrepriseDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une entreprise", description = "Met à jour une entreprise existante")
    public ResponseEntity<EntrepriseDTO> update(@PathVariable Long id,
                                                @Valid @RequestBody EntrepriseDTO entrepriseDTO) {
        EntrepriseDTO updated = entrepriseService.update(id, entrepriseDTO);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une entreprise", description = "Récupère une entreprise par son ID")
    public ResponseEntity<EntrepriseDTO> findById(@PathVariable Long id) {
        EntrepriseDTO entreprise = entrepriseService.findById(id);
        return ResponseEntity.ok(entreprise);
    }

    @GetMapping
    @Operation(summary = "Lister toutes les entreprises", description = "Récupère la liste de toutes les entreprises")
    public ResponseEntity<List<EntrepriseDTO>> findAll() {
        List<EntrepriseDTO> entreprises = entrepriseService.findAll();
        return ResponseEntity.ok(entreprises);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une entreprise", description = "Supprime une entreprise par son ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        entrepriseService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Rechercher par email", description = "Recherche une entreprise par email")
    public ResponseEntity<EntrepriseDTO> findByEmail(@PathVariable String email) {
        EntrepriseDTO entreprise = entrepriseService.findByEmail(email);
        return ResponseEntity.ok(entreprise);
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher par nom", description = "Recherche des entreprises par nom (partiel)")
    public ResponseEntity<List<EntrepriseDTO>> searchByNom(@RequestParam String nom) {
        List<EntrepriseDTO> entreprises = entrepriseService.findByNomContaining(nom);
        return ResponseEntity.ok(entreprises);
    }

    @GetMapping("/actif/{actif}")
    @Operation(summary = "Filtrer par statut", description = "Récupère les entreprises actives ou inactives")
    public ResponseEntity<List<EntrepriseDTO>> findByActif(@PathVariable Boolean actif) {
        List<EntrepriseDTO> entreprises = entrepriseService.findByActif(actif);
        return ResponseEntity.ok(entreprises);
    }

    @GetMapping("/{id}/with-departements")
    @Operation(summary = "Entreprise avec départements", description = "Récupère une entreprise avec ses départements")
    public ResponseEntity<EntrepriseDTO> findByIdWithDepartements(@PathVariable Long id) {
        EntrepriseDTO entreprise = entrepriseService.findByIdWithDepartements(id);
        return ResponseEntity.ok(entreprise);
    }

    @GetMapping("/count/actif/{actif}")
    @Operation(summary = "Compter par statut", description = "Compte les entreprises actives ou inactives")
    public ResponseEntity<Long> countByActif(@PathVariable Boolean actif) {
        long count = entrepriseService.countByActif(actif);
        return ResponseEntity.ok(count);
    }

}
