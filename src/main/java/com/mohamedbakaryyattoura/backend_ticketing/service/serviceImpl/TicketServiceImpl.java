package com.mohamedbakaryyattoura.backend_ticketing.service.serviceImpl;

import com.mohamedbakaryyattoura.backend_ticketing.dto.TicketDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.*;
import com.mohamedbakaryyattoura.backend_ticketing.exception.BusinessException;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceNotFoundException;
import com.mohamedbakaryyattoura.backend_ticketing.repository.CategoryRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.DepartementRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.TicketRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.UserRepository;
import com.mohamedbakaryyattoura.backend_ticketing.service.NotificationService;
import com.mohamedbakaryyattoura.backend_ticketing.service.TicketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional

public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;
    private final CategoryRepository categoryRepository;
    private final DepartementRepository departementRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    @Override
    public TicketDTO create(TicketDTO ticketDTO) {
        log.info("Création d'un nouveau ticket: {}", ticketDTO.getTitre());

        // Vérifier les entités liées
        Category category = categoryRepository.findById(ticketDTO.getCategorieId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", ticketDTO.getCategorieId()));

        Departement departement = departementRepository.findById(ticketDTO.getDepartementId())
                .orElseThrow(() -> new ResourceNotFoundException("Departement", "id", ticketDTO.getDepartementId()));

        User createur = userRepository.findById(ticketDTO.getCreateurId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", ticketDTO.getCreateurId()));

        Ticket ticket = ticketDTO.toEntity();
        ticket.setCategorie(category);
        ticket.setDepartement(departement);
        ticket.setCreateur(createur);

        // Générer la référence du ticket
        ticket.setReference(genererReference());

        // Définir le statut initial si non défini
        if (ticket.getStatut() == null) {
            ticket.setStatut(Status.NOUVEAU);
        }

        Ticket savedTicket = ticketRepository.save(ticket);

        // Créer une notification pour le département
        notificationService.creerNotificationPourDepartement(
                savedTicket,
                TypeNotification.CREATION_TICKET,
                "Nouveau ticket créé",
                "Un nouveau ticket a été créé: " + savedTicket.getTitre()
        );

        log.info("Ticket créé avec succès avec l'ID: {} et la référence: {}",
                savedTicket.getId(), savedTicket.getReference());
        return TicketDTO.fromEntity(savedTicket);
    }

    @Override
    public TicketDTO update(Long id, TicketDTO ticketDTO) {
        log.info("Mise à jour du ticket avec l'ID: {}", id);

        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", "id", id));

        Status ancienStatut = ticket.getStatut();

        ticket.setTitre(ticketDTO.getTitre());
        ticket.setDescription(ticketDTO.getDescription());
        ticket.setStatut(ticketDTO.getStatut());
        ticket.setPriorite(ticketDTO.getPriorite());

        // Mettre à jour la catégorie si changée
        if (ticketDTO.getCategorieId() != null &&
                !ticket.getCategorie().getId().equals(ticketDTO.getCategorieId())) {
            Category category = categoryRepository.findById(ticketDTO.getCategorieId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category", "id", ticketDTO.getCategorieId()));
            ticket.setCategorie(category);
        }

        Ticket updatedTicket = ticketRepository.save(ticket);

        // Notifier si le statut a changé
        if (!ancienStatut.equals(ticketDTO.getStatut())) {
            notificationService.notifierChangementStatut(updatedTicket, ancienStatut);
        }

        log.info("Ticket mis à jour avec succès: {}", updatedTicket.getId());
        return TicketDTO.fromEntity(updatedTicket);
    }

    @Override
    @Transactional(readOnly = true)
    public TicketDTO findById(Long id) {
        log.info("Recherche du ticket avec l'ID: {}", id);

        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", "id", id));

        return TicketDTO.fromEntity(ticket);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> findAll() {
        log.info("Récupération de tous les tickets");

        return ticketRepository.findAll().stream()
                .map(TicketDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        log.info("Suppression du ticket avec l'ID: {}", id);

        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", "id", id));

        ticketRepository.delete(ticket);
        log.info("Ticket supprimé avec succès: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public TicketDTO findByReference(String reference) {
        log.info("Recherche du ticket avec la référence: {}", reference);

        Ticket ticket = ticketRepository.findByReference(reference)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", "reference", reference));

        return TicketDTO.fromEntity(ticket);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> findByStatut(Status statut) {
        log.info("Recherche des tickets avec le statut: {}", statut);

        return ticketRepository.findByStatut(statut).stream()
                .map(TicketDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> findByPriorite(Priority priorite) {
        log.info("Recherche des tickets avec la priorité: {}", priorite);

        return ticketRepository.findByPriorite(priorite).stream()
                .map(TicketDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> findByDepartementId(Long departementId) {
        log.info("Recherche des tickets du département: {}", departementId);

        return ticketRepository.findByDepartementId(departementId).stream()
                .map(TicketDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> findByCategorieId(Long categorieId) {
        log.info("Recherche des tickets de la catégorie: {}", categorieId);

        return ticketRepository.findByCategorieId(categorieId).stream()
                .map(TicketDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> findByCreateurId(Long createurId) {
        log.info("Recherche des tickets créés par: {}", createurId);

        return ticketRepository.findByCreateurId(createurId).stream()
                .map(TicketDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> findByAssigneAId(Long assigneAId) {
        log.info("Recherche des tickets assignés à: {}", assigneAId);

        return ticketRepository.findByAssigneAId(assigneAId).stream()
                .map(TicketDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> findByDepartementIdAndStatut(Long departementId, Status statut) {
        log.info("Recherche des tickets du département {} avec le statut {}", departementId, statut);

        return ticketRepository.findByDepartementIdAndStatut(departementId, statut).stream()
                .map(TicketDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> findOpenTicketsByDepartement(Long departementId) {
        log.info("Recherche des tickets ouverts du département: {}", departementId);

        return ticketRepository.findOpenTicketsByDepartement(departementId).stream()
                .map(TicketDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TicketDTO findByIdWithDetails(Long id) {
        log.info("Recherche du ticket avec ses détails, ID: {}", id);

        Ticket ticket = ticketRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", "id", id));

        return TicketDTO.fromEntity(ticket);
    }

    @Override
    @Transactional(readOnly = true)
    public TicketDTO findByIdWithCommentaires(Long id) {
        log.info("Recherche du ticket avec ses commentaires, ID: {}", id);

        Ticket ticket = ticketRepository.findByIdWithCommentaires(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", "id", id));

        return TicketDTO.fromEntity(ticket);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> searchByTitreOrDescription(String search) {
        log.info("Recherche des tickets par titre ou description: {}", search);

        return ticketRepository.searchByTitreOrDescription(search).stream()
                .map(TicketDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public TicketDTO assignerTicket(Long ticketId, Long userId) {
        log.info("Assignation du ticket {} à l'utilisateur {}", ticketId, userId);

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", "id", ticketId));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        ticket.setAssigneA(user);

        // Changer le statut si nécessaire
        if (ticket.getStatut() == Status.NOUVEAU) {
            ticket.setStatut(Status.EN_COURS);
        }

        Ticket updatedTicket = ticketRepository.save(ticket);

        // Créer une notification pour l'utilisateur assigné
        notificationService.notifierAssignation(updatedTicket, user);

        log.info("Ticket assigné avec succès");
        return TicketDTO.fromEntity(updatedTicket);
    }

    @Override
    public TicketDTO changerStatut(Long ticketId, Status newStatut) {
        log.info("Changement du statut du ticket {} vers {}", ticketId, newStatut);

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", "id", ticketId));

        Status ancienStatut = ticket.getStatut();
        ticket.setStatut(newStatut);

        // Si fermé ou résolu, définir la date de clôture
        if (newStatut == Status.FERME || newStatut == Status.RESOLU) {
            ticket.setDateCloture(LocalDateTime.now());
        }

        Ticket updatedTicket = ticketRepository.save(ticket);

        // Notifier le changement de statut
        notificationService.notifierChangementStatut(updatedTicket, ancienStatut);

        log.info("Statut du ticket changé avec succès");
        return TicketDTO.fromEntity(updatedTicket);
    }

    @Override
    public TicketDTO cloturerTicket(Long ticketId) {
        log.info("Clôture du ticket: {}", ticketId);

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", "id", ticketId));

        if (ticket.getStatut() == Status.FERME) {
            throw new BusinessException("Le ticket est déjà fermé");
        }

        ticket.setStatut(Status.FERME);
        ticket.setDateCloture(LocalDateTime.now());

        Ticket updatedTicket = ticketRepository.save(ticket);

        // Notifier la clôture
        notificationService.notifierCloture(updatedTicket);

        log.info("Ticket clôturé avec succès");
        return TicketDTO.fromEntity(updatedTicket);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatut(Status statut) {
        return ticketRepository.countByStatut(statut);
    }
    @Override
    @Transactional(readOnly = true)
    public long countByDepartementId(Long departementId) {
        return ticketRepository.countByDepartementId(departementId);
    }


    @Override
    @Transactional(readOnly = true)
    public long countUnassignedTicketsByDepartement(Long departementId) {
        return ticketRepository.countByDepartementIdAndAssigneAIsNull(departementId);
    }


    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> findCriticalOpenTickets() {
        return ticketRepository.findByPrioriteAndStatut(Priority.HAUTE, Status.EN_COURS)
                .stream()
                .map(TicketDTO::fromEntity)
                .collect(Collectors.toList());
    }



    private String genererReference() {
        // Date sous forme YYYYMMDD
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        // Génération d’un nombre aléatoire sur 6 chiffres
        int random = (int) (Math.random() * 900000) + 100000;

        return "TCK-" + date + "-" + random;
    }


}
