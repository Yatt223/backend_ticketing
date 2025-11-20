package com.mohamedbakaryyattoura.backend_ticketing.service;

import com.mohamedbakaryyattoura.backend_ticketing.dto.EntrepriseDTO;

import java.util.List;

public interface EntrepriseService {
    EntrepriseDTO create(EntrepriseDTO entrepriseDTO);

    EntrepriseDTO update(Long id, EntrepriseDTO entrepriseDTO);

    EntrepriseDTO findById(Long id);

    List<EntrepriseDTO> findAll();

    void delete(Long id);

    EntrepriseDTO findByEmail(String email);

    List<EntrepriseDTO> findByNomContaining(String nom);

    List<EntrepriseDTO> findByActif(Boolean actif);

    EntrepriseDTO findByIdWithDepartements(Long id);

    long countByActif(Boolean actif);


}
