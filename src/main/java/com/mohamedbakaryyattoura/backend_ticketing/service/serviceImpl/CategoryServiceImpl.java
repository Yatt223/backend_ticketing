package com.mohamedbakaryyattoura.backend_ticketing.service.serviceImpl;

import com.mohamedbakaryyattoura.backend_ticketing.dto.CategoryDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Category;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceAlreadyExistsException;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceNotFoundException;
import com.mohamedbakaryyattoura.backend_ticketing.repository.CategoryRepository;
import com.mohamedbakaryyattoura.backend_ticketing.service.CategoryService;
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

public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public CategoryDTO create(CategoryDTO categoryDTO) {
        log.info("Création d'une nouvelle catégorie: {}", categoryDTO.getNom());

        // Vérifier si le nom existe déjà
        if (categoryRepository.existsByNom(categoryDTO.getNom())) {
            throw new ResourceAlreadyExistsException("Category", "nom", categoryDTO.getNom());
        }

        Category category = categoryDTO.toEntity();
        Category savedCategory = categoryRepository.save(category);

        log.info("Catégorie créée avec succès avec l'ID: {}", savedCategory.getId());
        return CategoryDTO.fromEntity(savedCategory);
    }

    @Override
    public CategoryDTO update(Long id, CategoryDTO categoryDTO) {
        log.info("Mise à jour de la catégorie avec l'ID: {}", id);

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));

        // Vérifier si le nom existe déjà pour une autre catégorie
        if (!category.getNom().equals(categoryDTO.getNom()) &&
                categoryRepository.existsByNom(categoryDTO.getNom())) {
            throw new ResourceAlreadyExistsException("Category", "nom", categoryDTO.getNom());
        }

        category.setNom(categoryDTO.getNom());
        category.setDescription(categoryDTO.getDescription());
        category.setCouleur(categoryDTO.getCouleur());
        category.setActif(categoryDTO.getActif());

        Category updatedCategory = categoryRepository.save(category);

        log.info("Catégorie mise à jour avec succès: {}", updatedCategory.getId());
        return CategoryDTO.fromEntity(updatedCategory);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryDTO findById(Long id) {
        log.info("Recherche de la catégorie avec l'ID: {}", id);

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));

        return CategoryDTO.fromEntity(category);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDTO> findAll() {
        log.info("Récupération de toutes les catégories");

        return categoryRepository.findAll().stream()
                .map(CategoryDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        log.info("Suppression de la catégorie avec l'ID: {}", id);

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));

        categoryRepository.delete(category);
        log.info("Catégorie supprimée avec succès: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryDTO findByNom(String nom) {
        log.info("Recherche de la catégorie avec le nom: {}", nom);

        Category category = categoryRepository.findByNom(nom)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "nom", nom));

        return CategoryDTO.fromEntity(category);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDTO> findByNomContaining(String nom) {
        log.info("Recherche des catégories contenant: {}", nom);

        return categoryRepository.findByNomContaining(nom).stream()
                .map(CategoryDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDTO> findByActif(Boolean actif) {
        log.info("Recherche des catégories actives: {}", actif);

        return categoryRepository.findByActif(actif).stream()
                .map(CategoryDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryDTO findByIdWithTickets(Long id) {
        log.info("Recherche de la catégorie avec ses tickets, ID: {}", id);

        Category category = categoryRepository.findByIdWithTickets(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));

        return CategoryDTO.fromEntity(category);
    }

    @Override
    @Transactional(readOnly = true)
    public long countTicketsByCategorieId(Long categorieId) {
        return categoryRepository.countTicketsByCategorieId(categorieId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDTO> findAllOrderByNom() {
        log.info("Récupération de toutes les catégories triées par nom");

        return categoryRepository.findAllByOrderByNomAsc().stream()
                .map(CategoryDTO::fromEntity)
                .collect(Collectors.toList());
    }


}
