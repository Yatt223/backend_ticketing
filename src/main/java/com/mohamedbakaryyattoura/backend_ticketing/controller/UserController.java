package com.mohamedbakaryyattoura.backend_ticketing.controller;

import com.mohamedbakaryyattoura.backend_ticketing.dto.UserDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Role;
import com.mohamedbakaryyattoura.backend_ticketing.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "Utilisateurs", description = "API de gestion des utilisateurs")

public class UserController {
    private final UserService userService;

    @PostMapping
    @Operation(summary = "Créer un utilisateur", description = "Crée un nouvel utilisateur")
    public ResponseEntity<UserDTO> create(@Valid @RequestBody UserDTO userDTO) {
        UserDTO created = userService.create(userDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un utilisateur", description = "Met à jour un utilisateur existant")
    public ResponseEntity<UserDTO> update(@PathVariable Long id,
                                          @Valid @RequestBody UserDTO userDTO) {
        UserDTO updated = userService.update(id, userDTO);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un utilisateur", description = "Récupère un utilisateur par son ID")
    public ResponseEntity<UserDTO> findById(@PathVariable Long id) {
        UserDTO user = userService.findById(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping
    @Operation(summary = "Lister tous les utilisateurs", description = "Récupère la liste de tous les utilisateurs")
    public ResponseEntity<List<UserDTO>> findAll() {
        List<UserDTO> users = userService.findAll();
        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un utilisateur", description = "Supprime un utilisateur par son ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Rechercher par email", description = "Recherche un utilisateur par email")
    public ResponseEntity<UserDTO> findByEmail(@PathVariable String email) {
        UserDTO user = userService.findByEmail(email);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/departement/{departementId}")
    @Operation(summary = "Utilisateurs par département", description = "Récupère les utilisateurs d'un département")
    public ResponseEntity<List<UserDTO>> findByDepartementId(@PathVariable Long departementId) {
        List<UserDTO> users = userService.findByDepartementId(departementId);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/departement/{departementId}/actif/{actif}")
    @Operation(summary = "Utilisateurs actifs par département", description = "Récupère les utilisateurs actifs/inactifs d'un département")
    public ResponseEntity<List<UserDTO>> findByDepartementIdAndActif(@PathVariable Long departementId,
                                                                     @PathVariable Boolean actif) {
        List<UserDTO> users = userService.findByDepartementIdAndActif(departementId, actif);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/role/{role}")
    @Operation(summary = "Utilisateurs par rôle", description = "Récupère les utilisateurs par rôle")
    public ResponseEntity<List<UserDTO>> findByRole(@PathVariable Role role) {
        List<UserDTO> users = userService.findByRole(role);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/role/{role}/departement/{departementId}")
    @Operation(summary = "Utilisateurs par rôle et département", description = "Récupère les utilisateurs par rôle dans un département")
    public ResponseEntity<List<UserDTO>> findByRoleAndDepartementId(@PathVariable Role role,
                                                                    @PathVariable Long departementId) {
        List<UserDTO> users = userService.findByRoleAndDepartementId(role, departementId);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/actif/{actif}")
    @Operation(summary = "Filtrer par statut", description = "Récupère les utilisateurs actifs ou inactifs")
    public ResponseEntity<List<UserDTO>> findByActif(@PathVariable Boolean actif) {
        List<UserDTO> users = userService.findByActif(actif);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher par nom ou prénom", description = "Recherche des utilisateurs par nom ou prénom")
    public ResponseEntity<List<UserDTO>> searchByNomOrPrenom(@RequestParam String search) {
        List<UserDTO> users = userService.searchByNomOrPrenom(search);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}/with-departement")
    @Operation(summary = "Utilisateur avec département", description = "Récupère un utilisateur avec son département")
    public ResponseEntity<UserDTO> findByIdWithDepartement(@PathVariable Long id) {
        UserDTO user = userService.findByIdWithDepartement(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/count/departement/{departementId}")
    @Operation(summary = "Compter par département", description = "Compte les utilisateurs d'un département")
    public ResponseEntity<Long> countByDepartementId(@PathVariable Long departementId) {
        long count = userService.countByDepartementId(departementId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/role/{role}")
    @Operation(summary = "Compter par rôle", description = "Compte les utilisateurs par rôle")
    public ResponseEntity<Long> countByRole(@PathVariable Role role) {
        long count = userService.countByRole(role);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/managers/departement/{departementId}")
    @Operation(summary = "Managers par département", description = "Récupère les managers d'un département")
    public ResponseEntity<List<UserDTO>> findManagersByDepartement(@PathVariable Long departementId) {
        List<UserDTO> managers = userService.findManagersByDepartement(departementId);
        return ResponseEntity.ok(managers);
    }

}
