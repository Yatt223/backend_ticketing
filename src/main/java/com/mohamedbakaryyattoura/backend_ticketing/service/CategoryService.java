package com.mohamedbakaryyattoura.backend_ticketing.service;

import com.mohamedbakaryyattoura.backend_ticketing.dto.CategoryDTO;

import java.util.List;

public interface CategoryService {
    CategoryDTO create(CategoryDTO categoryDTO);

    CategoryDTO update(Long id, CategoryDTO categoryDTO);

    CategoryDTO findById(Long id);

    List<CategoryDTO> findAll();

    void delete(Long id);

    CategoryDTO findByNom(String nom);

    List<CategoryDTO> findByNomContaining(String nom);

    List<CategoryDTO> findByActif(Boolean actif);

    CategoryDTO findByIdWithTickets(Long id);

    long countTicketsByCategorieId(Long categorieId);

    List<CategoryDTO> findAllOrderByNom();

}
