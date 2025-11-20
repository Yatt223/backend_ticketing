package com.mohamedbakaryyattoura.backend_ticketing.service.serviceImpl;

import com.mohamedbakaryyattoura.backend_ticketing.dto.UserDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Departement;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Role;
import com.mohamedbakaryyattoura.backend_ticketing.entity.User;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceAlreadyExistsException;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceNotFoundException;
import com.mohamedbakaryyattoura.backend_ticketing.repository.DepartementRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.UserRepository;
import com.mohamedbakaryyattoura.backend_ticketing.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final DepartementRepository departementRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDTO create(UserDTO userDTO) {
        log.info("Création d'un nouvel utilisateur: {}", userDTO.getEmail());

        // Vérifier si l'email existe déjà
        if (userRepository.existsByEmail(userDTO.getEmail())) {
            throw new ResourceAlreadyExistsException("User", "email", userDTO.getEmail());
        }

        // Vérifier si le département existe
        Departement departement = departementRepository.findById(userDTO.getDepartementId())
                .orElseThrow(() -> new ResourceNotFoundException("Departement", "id", userDTO.getDepartementId()));

        User user = userDTO.toEntity();
        user.setDepartement(departement);

        // Encoder le mot de passe
        user.setMotDePasse(passwordEncoder.encode(userDTO.getMotDePasse()));

        User savedUser = userRepository.save(user);

        log.info("Utilisateur créé avec succès avec l'ID: {}", savedUser.getId());
        return UserDTO.fromEntity(savedUser);
    }

    @Override
    public UserDTO update(Long id, UserDTO userDTO) {
        log.info("Mise à jour de l'utilisateur avec l'ID: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));

        // Vérifier si l'email existe déjà pour un autre utilisateur
        if (!user.getEmail().equals(userDTO.getEmail()) &&
                userRepository.existsByEmail(userDTO.getEmail())) {
            throw new ResourceAlreadyExistsException("User", "email", userDTO.getEmail());
        }

        user.setNom(userDTO.getNom());
        user.setPrenom(userDTO.getPrenom());
        user.setEmail(userDTO.getEmail());
        user.setTelephone(userDTO.getTelephone());
        user.setRole(userDTO.getRole());
        user.setActif(userDTO.getActif());

        // Mettre à jour le mot de passe si fourni
        if (userDTO.getMotDePasse() != null && !userDTO.getMotDePasse().isEmpty()) {
            user.setMotDePasse(passwordEncoder.encode(userDTO.getMotDePasse()));
        }

        // Mettre à jour le département si changé
        if (userDTO.getDepartementId() != null &&
                !user.getDepartement().getId().equals(userDTO.getDepartementId())) {
            Departement departement = departementRepository.findById(userDTO.getDepartementId())
                    .orElseThrow(() -> new ResourceNotFoundException("Departement", "id", userDTO.getDepartementId()));
            user.setDepartement(departement);
        }

        User updatedUser = userRepository.save(user);

        log.info("Utilisateur mis à jour avec succès: {}", updatedUser.getId());
        return UserDTO.fromEntity(updatedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO findById(Long id) {
        log.info("Recherche de l'utilisateur avec l'ID: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));

        return UserDTO.fromEntity(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> findAll() {
        log.info("Récupération de tous les utilisateurs");

        return userRepository.findAll().stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        log.info("Suppression de l'utilisateur avec l'ID: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));

        userRepository.delete(user);
        log.info("Utilisateur supprimé avec succès: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO findByEmail(String email) {
        log.info("Recherche de l'utilisateur avec l'email: {}", email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));

        return UserDTO.fromEntity(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> findByDepartementId(Long departementId) {
        log.info("Recherche des utilisateurs du département: {}", departementId);

        return userRepository.findByDepartementId(departementId).stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> findByDepartementIdAndActif(Long departementId, Boolean actif) {
        log.info("Recherche des utilisateurs actifs du département: {}", departementId);

        return userRepository.findByDepartementIdAndActif(departementId, actif).stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> findByRole(Role role) {
        log.info("Recherche des utilisateurs avec le rôle: {}", role);

        return userRepository.findByRole(role).stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> findByRoleAndDepartementId(Role role, Long departementId) {
        log.info("Recherche des utilisateurs avec le rôle {} dans le département {}", role, departementId);

        return userRepository.findByRoleAndDepartementId(role, departementId).stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> findByActif(Boolean actif) {
        log.info("Recherche des utilisateurs actifs: {}", actif);

        return userRepository.findByActif(actif).stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> searchByNomOrPrenom(String search) {
        log.info("Recherche des utilisateurs par nom ou prénom: {}", search);

        return userRepository.searchByNomOrPrenom(search).stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO findByIdWithDepartement(Long id) {
        log.info("Recherche de l'utilisateur avec son département, ID: {}", id);

        User user = userRepository.findByIdWithDepartement(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));

        return UserDTO.fromEntity(user);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByDepartementId(Long departementId) {
        return userRepository.countByDepartementId(departementId);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByRole(Role role) {
        return userRepository.countByRole(role);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> findManagersByDepartement(Long departementId) {
        log.info("Recherche des managers du département: {}", departementId);

        return userRepository.findManagersByDepartement(departementId).stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }
}
