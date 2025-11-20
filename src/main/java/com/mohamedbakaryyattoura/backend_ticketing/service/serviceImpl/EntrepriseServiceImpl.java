package com.mohamedbakaryyattoura.backend_ticketing.service.serviceImpl;

import com.mohamedbakaryyattoura.backend_ticketing.dto.EntrepriseDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Entreprise;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceAlreadyExistsException;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceNotFoundException;
import com.mohamedbakaryyattoura.backend_ticketing.repository.EntrepriseRepository;
import com.mohamedbakaryyattoura.backend_ticketing.service.EntrepriseService;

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

public class EntrepriseServiceImpl implements EntrepriseService {
    private final EntrepriseRepository entrepriseRepository;

    @Override
    public EntrepriseDTO create(EntrepriseDTO entrepriseDTO) {
        log.info("Création d'une nouvelle entreprise: {}", entrepriseDTO.getNom());

        // Vérifier si l'email existe déjà
        if (entrepriseRepository.existsByEmail(entrepriseDTO.getEmail())) {
            throw new ResourceAlreadyExistsException("Entreprise", "email", entrepriseDTO.getEmail());
        }

        Entreprise entreprise = entrepriseDTO.toEntity();
        Entreprise savedEntreprise = entrepriseRepository.save(entreprise);

        log.info("Entreprise créée avec succès avec l'ID: {}", savedEntreprise.getId());
        return EntrepriseDTO.fromEntity(savedEntreprise);
    }

    @Override
    public EntrepriseDTO update(Long id, EntrepriseDTO entrepriseDTO) {
        log.info("Mise à jour de l'entreprise avec l'ID: {}", id);

        Entreprise entreprise = entrepriseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise", "id", id));

        // Vérifier si l'email existe déjà pour une autre entreprise
        if (!entreprise.getEmail().equals(entrepriseDTO.getEmail()) &&
                entrepriseRepository.existsByEmail(entrepriseDTO.getEmail())) {
            throw new ResourceAlreadyExistsException("Entreprise", "email", entrepriseDTO.getEmail());
        }

        entreprise.setNom(entrepriseDTO.getNom());
        entreprise.setEmail(entrepriseDTO.getEmail());
        entreprise.setAdresse(entrepriseDTO.getAdresse());
        entreprise.setTelephone(entrepriseDTO.getTelephone());
        entreprise.setDescription(entrepriseDTO.getDescription());
        entreprise.setActif(entrepriseDTO.getActif());

        Entreprise updatedEntreprise = entrepriseRepository.save(entreprise);

        log.info("Entreprise mise à jour avec succès: {}", updatedEntreprise.getId());
        return EntrepriseDTO.fromEntity(updatedEntreprise);
    }

    @Override
    @Transactional(readOnly = true)
    public EntrepriseDTO findById(Long id) {
        log.info("Recherche de l'entreprise avec l'ID: {}", id);

        Entreprise entreprise = entrepriseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise", "id", id));

        return EntrepriseDTO.fromEntity(entreprise);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EntrepriseDTO> findAll() {
        log.info("Récupération de toutes les entreprises");

        return entrepriseRepository.findAll().stream()
                .map(EntrepriseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        log.info("Suppression de l'entreprise avec l'ID: {}", id);

        Entreprise entreprise = entrepriseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise", "id", id));

        entrepriseRepository.delete(entreprise);
        log.info("Entreprise supprimée avec succès: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public EntrepriseDTO findByEmail(String email) {
        log.info("Recherche de l'entreprise avec l'email: {}", email);

        Entreprise entreprise = entrepriseRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise", "email", email));

        return EntrepriseDTO.fromEntity(entreprise);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EntrepriseDTO> findByNomContaining(String nom) {
        log.info("Recherche des entreprises contenant: {}", nom);

        return entrepriseRepository.findByNomContaining(nom).stream()
                .map(EntrepriseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EntrepriseDTO> findByActif(Boolean actif) {
        log.info("Recherche des entreprises actives: {}", actif);

        return entrepriseRepository.findByActif(actif).stream()
                .map(EntrepriseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public EntrepriseDTO findByIdWithDepartements(Long id) {
        log.info("Recherche de l'entreprise avec ses départements, ID: {}", id);

        Entreprise entreprise = entrepriseRepository.findByIdWithDepartements(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entreprise", "id", id));

        return EntrepriseDTO.fromEntity(entreprise);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByActif(Boolean actif) {
        return entrepriseRepository.countByActif(actif);
    }


}
