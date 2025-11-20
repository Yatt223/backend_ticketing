package com.mohamedbakaryyattoura.backend_ticketing.service.serviceImpl;

import com.mohamedbakaryyattoura.backend_ticketing.dto.DepartementDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Departement;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Entreprise;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceAlreadyExistsException;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceNotFoundException;
import com.mohamedbakaryyattoura.backend_ticketing.repository.DepartementRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.EntrepriseRepository;
import com.mohamedbakaryyattoura.backend_ticketing.service.DepartementService;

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

public class DepartementServiceImpl implements DepartementService {
    private final DepartementRepository departementRepository;
    private final EntrepriseRepository entrepriseRepository;

    @Override
    public DepartementDTO create(DepartementDTO departementDTO) {
        log.info("Création d'un nouveau département: {}", departementDTO.getNom());

        // Vérifier si l'entreprise existe
        Entreprise entreprise = entrepriseRepository.findById(departementDTO.getEntrepriseId())
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise", "id", departementDTO.getEntrepriseId()));

        // Vérifier si le département existe déjà pour cette entreprise
        if (departementRepository.existsByNomAndEntrepriseId(departementDTO.getNom(), departementDTO.getEntrepriseId())) {
            throw new ResourceAlreadyExistsException("Département", "nom", departementDTO.getNom());
        }

        Departement departement = departementDTO.toEntity();
        departement.setEntreprise(entreprise);

        Departement savedDepartement = departementRepository.save(departement);

        log.info("Département créé avec succès avec l'ID: {}", savedDepartement.getId());
        return DepartementDTO.fromEntity(savedDepartement);
    }

    @Override
    public DepartementDTO update(Long id, DepartementDTO departementDTO) {
        log.info("Mise à jour du département avec l'ID: {}", id);

        Departement departement = departementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Departement", "id", id));

        // Vérifier si le nom existe déjà pour une autre département de la même entreprise
        if (!departement.getNom().equals(departementDTO.getNom()) &&
                departementRepository.existsByNomAndEntrepriseId(departementDTO.getNom(), departement.getEntreprise().getId())) {
            throw new ResourceAlreadyExistsException("Département", "nom", departementDTO.getNom());
        }

        departement.setNom(departementDTO.getNom());
        departement.setDescription(departementDTO.getDescription());
        departement.setActif(departementDTO.getActif());

        // Mettre à jour l'entreprise si changée
        if (departementDTO.getEntrepriseId() != null &&
                !departement.getEntreprise().getId().equals(departementDTO.getEntrepriseId())) {
            Entreprise entreprise = entrepriseRepository.findById(departementDTO.getEntrepriseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Entreprise", "id", departementDTO.getEntrepriseId()));
            departement.setEntreprise(entreprise);
        }

        Departement updatedDepartement = departementRepository.save(departement);

        log.info("Département mis à jour avec succès: {}", updatedDepartement.getId());
        return DepartementDTO.fromEntity(updatedDepartement);
    }

    @Override
    @Transactional(readOnly = true)
    public DepartementDTO findById(Long id) {
        log.info("Recherche du département avec l'ID: {}", id);

        Departement departement = departementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Departement", "id", id));

        return DepartementDTO.fromEntity(departement);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartementDTO> findAll() {
        log.info("Récupération de tous les départements");

        return departementRepository.findAll().stream()
                .map(DepartementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        log.info("Suppression du département avec l'ID: {}", id);

        Departement departement = departementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Departement", "id", id));

        departementRepository.delete(departement);
        log.info("Département supprimé avec succès: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartementDTO> findByEntrepriseId(Long entrepriseId) {
        log.info("Recherche des départements de l'entreprise: {}", entrepriseId);

        return departementRepository.findByEntrepriseId(entrepriseId).stream()
                .map(DepartementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartementDTO> findByEntrepriseIdAndActif(Long entrepriseId, Boolean actif) {
        log.info("Recherche des départements actifs de l'entreprise: {}", entrepriseId);

        return departementRepository.findByEntrepriseIdAndActif(entrepriseId, actif).stream()
                .map(DepartementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartementDTO> findByActif(Boolean actif) {
        log.info("Recherche des départements actifs: {}", actif);

        return departementRepository.findByActif(actif).stream()
                .map(DepartementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartementDTO> findByNomContaining(String nom) {
        log.info("Recherche des départements contenant: {}", nom);

        return departementRepository.findByNomContaining(nom).stream()
                .map(DepartementDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public DepartementDTO findByIdWithUsers(Long id) {
        log.info("Recherche du département avec ses utilisateurs, ID: {}", id);

        Departement departement = departementRepository.findByIdWithUsers(id)
                .orElseThrow(() -> new ResourceNotFoundException("Departement", "id", id));

        return DepartementDTO.fromEntity(departement);
    }

    @Override
    @Transactional(readOnly = true)
    public DepartementDTO findByIdWithTickets(Long id) {
        log.info("Recherche du département avec ses tickets, ID: {}", id);

        Departement departement = departementRepository.findByIdWithTickets(id)
                .orElseThrow(() -> new ResourceNotFoundException("Departement", "id", id));

        return DepartementDTO.fromEntity(departement);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByEntrepriseId(Long entrepriseId) {
        return departementRepository.countByEntrepriseId(entrepriseId);
    }


}
