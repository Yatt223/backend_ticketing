package com.mohamedbakaryyattoura.backend_ticketing.service.serviceImpl;

import com.mohamedbakaryyattoura.backend_ticketing.dto.CommentDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Comment;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Ticket;
import com.mohamedbakaryyattoura.backend_ticketing.entity.User;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceNotFoundException;
import com.mohamedbakaryyattoura.backend_ticketing.repository.CommentRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.TicketRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.UserRepository;
import com.mohamedbakaryyattoura.backend_ticketing.service.CommentService;
import com.mohamedbakaryyattoura.backend_ticketing.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional

public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    @Override
    public CommentDTO create(CommentDTO commentDTO) {
        log.info("Création d'un nouveau commentaire pour le ticket: {}", commentDTO.getTicketId());

        // Vérifier les entités liées
        Ticket ticket = ticketRepository.findById(commentDTO.getTicketId())
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", "id", commentDTO.getTicketId()));

        User auteur = userRepository.findById(commentDTO.getAuteurId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", commentDTO.getAuteurId()));

        Comment comment = commentDTO.toEntity();
        comment.setTicket(ticket);
        comment.setAuteur(auteur);

        Comment savedComment = commentRepository.save(comment);

        // Créer une notification pour les parties prenantes du ticket
        notificationService.notifierNouveauCommentaire(ticket, auteur, comment);

        log.info("Commentaire créé avec succès avec l'ID: {}", savedComment.getId());
        return CommentDTO.fromEntity(savedComment);
    }

    @Override
    public CommentDTO update(Long id, CommentDTO commentDTO) {
        log.info("Mise à jour du commentaire avec l'ID: {}", id);

        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment", "id", id));

        comment.setContenu(commentDTO.getContenu());
        comment.setInterne(commentDTO.getInterne());

        Comment updatedComment = commentRepository.save(comment);

        log.info("Commentaire mis à jour avec succès: {}", updatedComment.getId());
        return CommentDTO.fromEntity(updatedComment);
    }

    @Override
    @Transactional(readOnly = true)
    public CommentDTO findById(Long id) {
        log.info("Recherche du commentaire avec l'ID: {}", id);

        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment", "id", id));

        return CommentDTO.fromEntity(comment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentDTO> findAll() {
        log.info("Récupération de tous les commentaires");

        return commentRepository.findAll().stream()
                .map(CommentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        log.info("Suppression du commentaire avec l'ID: {}", id);

        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment", "id", id));

        commentRepository.delete(comment);
        log.info("Commentaire supprimé avec succès: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentDTO> findByTicketId(Long ticketId) {
        log.info("Recherche des commentaires du ticket: {}", ticketId);

        return commentRepository.findByTicketId(ticketId).stream()
                .map(CommentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentDTO> findByTicketIdOrderByDate(Long ticketId) {
        log.info("Recherche des commentaires du ticket triés par date: {}", ticketId);

        return commentRepository.findByTicketIdOrderByDateCreationAsc(ticketId).stream()
                .map(CommentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentDTO> findByAuteurId(Long auteurId) {
        log.info("Recherche des commentaires de l'auteur: {}", auteurId);

        return commentRepository.findByAuteurId(auteurId).stream()
                .map(CommentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentDTO> findByTicketIdAndInterne(Long ticketId, Boolean interne) {
        log.info("Recherche des commentaires {} du ticket: {}",
                interne ? "internes" : "publics", ticketId);

        return commentRepository.findByTicketIdAndInterne(ticketId, interne).stream()
                .map(CommentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentDTO> findPublicCommentsByTicket(Long ticketId) {
        log.info("Recherche des commentaires publics du ticket: {}", ticketId);

        return commentRepository.findPublicCommentsByTicket(ticketId).stream()
                .map(CommentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CommentDTO findByIdWithDetails(Long id) {
        log.info("Recherche du commentaire avec ses détails, ID: {}", id);

        Comment comment = commentRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment", "id", id));

        return CommentDTO.fromEntity(comment);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByTicketId(Long ticketId) {
        return commentRepository.countByTicketId(ticketId);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByAuteurId(Long auteurId) {
        return commentRepository.countByAuteurId(auteurId);
    }

}
