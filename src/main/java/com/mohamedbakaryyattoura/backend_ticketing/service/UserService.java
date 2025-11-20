package com.mohamedbakaryyattoura.backend_ticketing.service;

import com.mohamedbakaryyattoura.backend_ticketing.dto.UserDTO;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Role;

import java.util.List;

public interface UserService {
    UserDTO create(UserDTO userDTO);

    UserDTO update(Long id, UserDTO userDTO);

    UserDTO findById(Long id);

    List<UserDTO> findAll();

    void delete(Long id);

    UserDTO findByEmail(String email);

    List<UserDTO> findByDepartementId(Long departementId);

    List<UserDTO> findByDepartementIdAndActif(Long departementId, Boolean actif);

    List<UserDTO> findByRole(Role role);

    List<UserDTO> findByRoleAndDepartementId(Role role, Long departementId);

    List<UserDTO> findByActif(Boolean actif);

    List<UserDTO> searchByNomOrPrenom(String search);

    UserDTO findByIdWithDepartement(Long id);

    long countByDepartementId(Long departementId);

    long countByRole(Role role);

    List<UserDTO> findManagersByDepartement(Long departementId);

}
