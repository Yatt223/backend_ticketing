package com.mohamedbakaryyattoura.backend_ticketing.service;

import com.mohamedbakaryyattoura.backend_ticketing.dto.DepartementDTO;

import java.util.List;

public interface DepartementService {
    DepartementDTO create(DepartementDTO departementDTO);

    DepartementDTO update(Long id, DepartementDTO departementDTO);

    DepartementDTO findById(Long id);

    List<DepartementDTO> findAll();

    void delete(Long id);

    List<DepartementDTO> findByEntrepriseId(Long entrepriseId);

    List<DepartementDTO> findByEntrepriseIdAndActif(Long entrepriseId, Boolean actif);

    List<DepartementDTO> findByActif(Boolean actif);

    List<DepartementDTO> findByNomContaining(String nom);

    DepartementDTO findByIdWithUsers(Long id);

    DepartementDTO findByIdWithTickets(Long id);

    long countByEntrepriseId(Long entrepriseId);

}
