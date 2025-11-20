package com.mohamedbakaryyattoura.backend_ticketing.service;

import com.mohamedbakaryyattoura.backend_ticketing.dto.CommentDTO;

import java.util.List;

public interface CommentService {
    CommentDTO create(CommentDTO commentDTO);

    CommentDTO update(Long id, CommentDTO commentDTO);

    CommentDTO findById(Long id);

    List<CommentDTO> findAll();

    void delete(Long id);

    List<CommentDTO> findByTicketId(Long ticketId);

    List<CommentDTO> findByTicketIdOrderByDate(Long ticketId);

    List<CommentDTO> findByAuteurId(Long auteurId);

    List<CommentDTO> findByTicketIdAndInterne(Long ticketId, Boolean interne);

    List<CommentDTO> findPublicCommentsByTicket(Long ticketId);

    CommentDTO findByIdWithDetails(Long id);

    long countByTicketId(Long ticketId);

    long countByAuteurId(Long auteurId);

}
