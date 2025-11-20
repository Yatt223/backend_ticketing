package com.mohamedbakaryyattoura.backend_ticketing.controller;

import com.mohamedbakaryyattoura.backend_ticketing.dto.CommentDTO;
import com.mohamedbakaryyattoura.backend_ticketing.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
@Tag(name = "Commentaires", description = "API de gestion des commentaires")

public class CommentController {
    private final CommentService commentService;

    @PostMapping
    @Operation(summary = "Créer un commentaire", description = "Crée un nouveau commentaire")
    public ResponseEntity<CommentDTO> create(@Valid @RequestBody CommentDTO commentDTO) {
        CommentDTO created = commentService.create(commentDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un commentaire", description = "Met à jour un commentaire existant")
    public ResponseEntity<CommentDTO> update(@PathVariable Long id,
                                             @Valid @RequestBody CommentDTO commentDTO) {
        CommentDTO updated = commentService.update(id, commentDTO);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un commentaire", description = "Récupère un commentaire par son ID")
    public ResponseEntity<CommentDTO> findById(@PathVariable Long id) {
        CommentDTO comment = commentService.findById(id);
        return ResponseEntity.ok(comment);
    }

    @GetMapping
    @Operation(summary = "Lister tous les commentaires", description = "Récupère la liste de tous les commentaires")
    public ResponseEntity<List<CommentDTO>> findAll() {
        List<CommentDTO> comments = commentService.findAll();
        return ResponseEntity.ok(comments);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un commentaire", description = "Supprime un commentaire par son ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        commentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/ticket/{ticketId}")
    @Operation(summary = "Commentaires par ticket", description = "Récupère les commentaires d'un ticket")
    public ResponseEntity<List<CommentDTO>> findByTicketId(@PathVariable Long ticketId) {
        List<CommentDTO> comments = commentService.findByTicketId(ticketId);
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/ticket/{ticketId}/ordered")
    @Operation(summary = "Commentaires triés par date", description = "Récupère les commentaires d'un ticket triés par date")
    public ResponseEntity<List<CommentDTO>> findByTicketIdOrderByDate(@PathVariable Long ticketId) {
        List<CommentDTO> comments = commentService.findByTicketIdOrderByDate(ticketId);
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/auteur/{auteurId}")
    @Operation(summary = "Commentaires par auteur", description = "Récupère les commentaires d'un auteur")
    public ResponseEntity<List<CommentDTO>> findByAuteurId(@PathVariable Long auteurId) {
        List<CommentDTO> comments = commentService.findByAuteurId(auteurId);
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/ticket/{ticketId}/interne/{interne}")
    @Operation(summary = "Commentaires internes/publics", description = "Récupère les commentaires internes ou publics d'un ticket")
    public ResponseEntity<List<CommentDTO>> findByTicketIdAndInterne(@PathVariable Long ticketId,
                                                                     @PathVariable Boolean interne) {
        List<CommentDTO> comments = commentService.findByTicketIdAndInterne(ticketId, interne);
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/ticket/{ticketId}/public")
    @Operation(summary = "Commentaires publics", description = "Récupère les commentaires publics d'un ticket")
    public ResponseEntity<List<CommentDTO>> findPublicCommentsByTicket(@PathVariable Long ticketId) {
        List<CommentDTO> comments = commentService.findPublicCommentsByTicket(ticketId);
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/{id}/details")
    @Operation(summary = "Commentaire avec détails", description = "Récupère un commentaire avec ses détails")
    public ResponseEntity<CommentDTO> findByIdWithDetails(@PathVariable Long id) {
        CommentDTO comment = commentService.findByIdWithDetails(id);
        return ResponseEntity.ok(comment);
    }

    @GetMapping("/count/ticket/{ticketId}")
    @Operation(summary = "Compter par ticket", description = "Compte les commentaires d'un ticket")
    public ResponseEntity<Long> countByTicketId(@PathVariable Long ticketId) {
        long count = commentService.countByTicketId(ticketId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/auteur/{auteurId}")
    @Operation(summary = "Compter par auteur", description = "Compte les commentaires d'un auteur")
    public ResponseEntity<Long> countByAuteurId(@PathVariable Long auteurId) {
        long count = commentService.countByAuteurId(auteurId);
        return ResponseEntity.ok(count);
    }

}
