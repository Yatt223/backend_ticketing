package com.mohamedbakaryyattoura.backend_ticketing.service;

import com.mohamedbakaryyattoura.backend_ticketing.dto.TicketDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Priority;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Status;

import java.util.List;

public interface TicketService {
    TicketDTO create(TicketDTO ticketDTO);

    TicketDTO update(Long id, TicketDTO ticketDTO);

    TicketDTO findById(Long id);

    List<TicketDTO> findAll();

    void delete(Long id);

    TicketDTO findByReference(String reference);

    List<TicketDTO> findByStatut(Status statut);

    List<TicketDTO> findByPriorite(Priority priorite);

    List<TicketDTO> findByDepartementId(Long departementId);

    List<TicketDTO> findByCategorieId(Long categorieId);

    List<TicketDTO> findByCreateurId(Long createurId);

    List<TicketDTO> findByAssigneAId(Long assigneAId);

    List<TicketDTO> findByDepartementIdAndStatut(Long departementId, Status statut);

    List<TicketDTO> findOpenTicketsByDepartement(Long departementId);

    TicketDTO findByIdWithDetails(Long id);

    TicketDTO findByIdWithCommentaires(Long id);

    List<TicketDTO> searchByTitreOrDescription(String search);

    TicketDTO assignerTicket(Long ticketId, Long userId);

    TicketDTO changerStatut(Long ticketId, Status newStatut);

    TicketDTO cloturerTicket(Long ticketId);

    long countByStatut(Status statut);

    long countByDepartementId(Long departementId);

    long countUnassignedTicketsByDepartement(Long departementId);



    List<TicketDTO> findCriticalOpenTickets();


}
