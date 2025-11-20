package com.mohamedbakaryyattoura.backend_ticketing.controller;


import com.mohamedbakaryyattoura.backend_ticketing.dto.CategoryDTO;
import com.mohamedbakaryyattoura.backend_ticketing.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
@Tag(name = "Catégories", description = "API de gestion des catégories de tickets")

public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    @Operation(summary = "Créer une catégorie", description = "Crée une nouvelle catégorie")
    public ResponseEntity<CategoryDTO> create(@Valid @RequestBody CategoryDTO categoryDTO) {
        CategoryDTO created = categoryService.create(categoryDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une catégorie", description = "Met à jour une catégorie existante")
    public ResponseEntity<CategoryDTO> update(@PathVariable Long id,
                                              @Valid @RequestBody CategoryDTO categoryDTO) {
        CategoryDTO updated = categoryService.update(id, categoryDTO);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une catégorie", description = "Récupère une catégorie par son ID")
    public ResponseEntity<CategoryDTO> findById(@PathVariable Long id) {
        CategoryDTO category = categoryService.findById(id);
        return ResponseEntity.ok(category);
    }

    @GetMapping
    @Operation(summary = "Lister toutes les catégories", description = "Récupère la liste de toutes les catégories")
    public ResponseEntity<List<CategoryDTO>> findAll() {
        List<CategoryDTO> categories = categoryService.findAll();
        return ResponseEntity.ok(categories);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une catégorie", description = "Supprime une catégorie par son ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/nom/{nom}")
    @Operation(summary = "Rechercher par nom", description = "Recherche une catégorie par nom")
    public ResponseEntity<CategoryDTO> findByNom(@PathVariable String nom) {
        CategoryDTO category = categoryService.findByNom(nom);
        return ResponseEntity.ok(category);
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher par nom partiel", description = "Recherche des catégories par nom (partiel)")
    public ResponseEntity<List<CategoryDTO>> searchByNom(@RequestParam String nom) {
        List<CategoryDTO> categories = categoryService.findByNomContaining(nom);
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/actif/{actif}")
    @Operation(summary = "Filtrer par statut", description = "Récupère les catégories actives ou inactives")
    public ResponseEntity<List<CategoryDTO>> findByActif(@PathVariable Boolean actif) {
        List<CategoryDTO> categories = categoryService.findByActif(actif);
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}/with-tickets")
    @Operation(summary = "Catégorie avec tickets", description = "Récupère une catégorie avec ses tickets")
    public ResponseEntity<CategoryDTO> findByIdWithTickets(@PathVariable Long id) {
        CategoryDTO category = categoryService.findByIdWithTickets(id);
        return ResponseEntity.ok(category);
    }

    @GetMapping("/count/tickets/{categorieId}")
    @Operation(summary = "Compter les tickets", description = "Compte les tickets d'une catégorie")
    public ResponseEntity<Long> countTicketsByCategorieId(@PathVariable Long categorieId) {
        long count = categoryService.countTicketsByCategorieId(categorieId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/ordered")
    @Operation(summary = "Liste triée par nom", description = "Récupère toutes les catégories triées par nom")
    public ResponseEntity<List<CategoryDTO>> findAllOrderByNom() {
        List<CategoryDTO> categories = categoryService.findAllOrderByNom();
        return ResponseEntity.ok(categories);
    }

}
