package com.mohamedbakaryyattoura.backend_ticketing.controller;

import com.mohamedbakaryyattoura.backend_ticketing.dto.TicketDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Priority;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Status;
import com.mohamedbakaryyattoura.backend_ticketing.service.TicketService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
@Tag(name = "Tickets", description = "API de gestion des tickets")

public class TicketController {

    private final TicketService ticketService;

    @PostMapping
    @Operation(summary = "Créer un ticket", description = "Crée un nouveau ticket")
    public ResponseEntity<TicketDTO> create(@Valid @RequestBody TicketDTO ticketDTO) {
        TicketDTO created = ticketService.create(ticketDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un ticket", description = "Met à jour un ticket existant")
    public ResponseEntity<TicketDTO> update(@PathVariable Long id,
                                            @Valid @RequestBody TicketDTO ticketDTO) {
        TicketDTO updated = ticketService.update(id, ticketDTO);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un ticket", description = "Récupère un ticket par son ID")
    public ResponseEntity<TicketDTO> findById(@PathVariable Long id) {
        TicketDTO ticket = ticketService.findById(id);
        return ResponseEntity.ok(ticket);
    }

    @GetMapping
    @Operation(summary = "Lister tous les tickets", description = "Récupère la liste de tous les tickets")
    public ResponseEntity<List<TicketDTO>> findAll() {
        List<TicketDTO> tickets = ticketService.findAll();
        return ResponseEntity.ok(tickets);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un ticket", description = "Supprime un ticket par son ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ticketService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/reference/{reference}")
    @Operation(summary = "Rechercher par référence", description = "Recherche un ticket par sa référence")
    public ResponseEntity<TicketDTO> findByReference(@PathVariable String reference) {
        TicketDTO ticket = ticketService.findByReference(reference);
        return ResponseEntity.ok(ticket);
    }

    @GetMapping("/statut/{statut}")
    @Operation(summary = "Tickets par statut", description = "Récupère les tickets par statut")
    public ResponseEntity<List<TicketDTO>> findByStatut(@PathVariable Status statut) {
        List<TicketDTO> tickets = ticketService.findByStatut(statut);
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/priorite/{priorite}")
    @Operation(summary = "Tickets par priorité", description = "Récupère les tickets par priorité")
    public ResponseEntity<List<TicketDTO>> findByPriorite(@PathVariable Priority priorite) {
        List<TicketDTO> tickets = ticketService.findByPriorite(priorite);
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/departement/{departementId}")
    @Operation(summary = "Tickets par département", description = "Récupère les tickets d'un département")
    public ResponseEntity<List<TicketDTO>> findByDepartementId(@PathVariable Long departementId) {
        List<TicketDTO> tickets = ticketService.findByDepartementId(departementId);
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/categorie/{categorieId}")
    @Operation(summary = "Tickets par catégorie", description = "Récupère les tickets d'une catégorie")
    public ResponseEntity<List<TicketDTO>> findByCategorieId(@PathVariable Long categorieId) {
        List<TicketDTO> tickets = ticketService.findByCategorieId(categorieId);
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/createur/{createurId}")
    @Operation(summary = "Tickets par créateur", description = "Récupère les tickets créés par un utilisateur")
    public ResponseEntity<List<TicketDTO>> findByCreateurId(@PathVariable Long createurId) {
        List<TicketDTO> tickets = ticketService.findByCreateurId(createurId);
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/assigne/{assigneAId}")
    @Operation(summary = "Tickets assignés", description = "Récupère les tickets assignés à un utilisateur")
    public ResponseEntity<List<TicketDTO>> findByAssigneAId(@PathVariable Long assigneAId) {
        List<TicketDTO> tickets = ticketService.findByAssigneAId(assigneAId);
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/departement/{departementId}/statut/{statut}")
    @Operation(summary = "Tickets par département et statut", description = "Récupère les tickets d'un département avec un statut donné")
    public ResponseEntity<List<TicketDTO>> findByDepartementIdAndStatut(@PathVariable Long departementId,
                                                                        @PathVariable Status statut) {
        List<TicketDTO> tickets = ticketService.findByDepartementIdAndStatut(departementId, statut);
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/departement/{departementId}/open")
    @Operation(summary = "Tickets ouverts par département", description = "Récupère les tickets ouverts d'un département")
    public ResponseEntity<List<TicketDTO>> findOpenTicketsByDepartement(@PathVariable Long departementId) {
        List<TicketDTO> tickets = ticketService.findOpenTicketsByDepartement(departementId);
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/{id}/details")
    @Operation(summary = "Ticket avec détails", description = "Récupère un ticket avec tous ses détails")
    public ResponseEntity<TicketDTO> findByIdWithDetails(@PathVariable Long id) {
        TicketDTO ticket = ticketService.findByIdWithDetails(id);
        return ResponseEntity.ok(ticket);
    }

    @GetMapping("/{id}/commentaires")
    @Operation(summary = "Ticket avec commentaires", description = "Récupère un ticket avec ses commentaires")
    public ResponseEntity<TicketDTO> findByIdWithCommentaires(@PathVariable Long id) {
        TicketDTO ticket = ticketService.findByIdWithCommentaires(id);
        return ResponseEntity.ok(ticket);
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher tickets", description = "Recherche des tickets par titre ou description")
    public ResponseEntity<List<TicketDTO>> searchByTitreOrDescription(@RequestParam String search) {
        List<TicketDTO> tickets = ticketService.searchByTitreOrDescription(search);
        return ResponseEntity.ok(tickets);
    }

    @PatchMapping("/{ticketId}/assigner/{userId}")
    @Operation(summary = "Assigner un ticket", description = "Assigne un ticket à un utilisateur")
    public ResponseEntity<TicketDTO> assignerTicket(@PathVariable Long ticketId,
                                                    @PathVariable Long userId) {
        TicketDTO ticket = ticketService.assignerTicket(ticketId, userId);
        return ResponseEntity.ok(ticket);
    }

    @PatchMapping("/{ticketId}/statut/{newStatut}")
    @Operation(summary = "Changer le statut", description = "Change le statut d'un ticket")
    public ResponseEntity<TicketDTO> changerStatut(@PathVariable Long ticketId,
                                                   @PathVariable Status newStatut) {
        TicketDTO ticket = ticketService.changerStatut(ticketId, newStatut);
        return ResponseEntity.ok(ticket);
    }

    @PatchMapping("/{ticketId}/cloturer")
    @Operation(summary = "Clôturer un ticket", description = "Clôture un ticket")
    public ResponseEntity<TicketDTO> cloturerTicket(@PathVariable Long ticketId) {
        TicketDTO ticket = ticketService.cloturerTicket(ticketId);
        return ResponseEntity.ok(ticket);
    }

    @GetMapping("/count/statut/{statut}")
    @Operation(summary = "Compter par statut", description = "Compte les tickets par statut")
    public ResponseEntity<Long> countByStatut(@PathVariable Status statut) {
        long count = ticketService.countByStatut(statut);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/departement/{departementId}")
    @Operation(summary = "Compter par département", description = "Compte les tickets d'un département")
    public ResponseEntity<Long> countByDepartementId(@PathVariable Long departementId) {
        long count = ticketService.countByDepartementId(departementId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/departement/{departementId}/unassigned")
    @Operation(summary = "Compter non assignés", description = "Compte les tickets non assignés d'un département")
    public ResponseEntity<Long> countUnassignedTicketsByDepartement(@PathVariable Long departementId) {
        long count = ticketService.countUnassignedTicketsByDepartement(departementId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/critical")
    @Operation(summary = "Tickets critiques ouverts", description = "Récupère les tickets critiques ouverts")
    public ResponseEntity<List<TicketDTO>> findCriticalOpenTickets() {
        List<TicketDTO> tickets = ticketService.findCriticalOpenTickets();
        return ResponseEntity.ok(tickets);
    }


}
