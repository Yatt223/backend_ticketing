package com.mohamedbakaryyattoura.backend_ticketing.service.serviceImpl;

import com.mohamedbakaryyattoura.backend_ticketing.dto.AuthResponse;
import com.mohamedbakaryyattoura.backend_ticketing.dto.LoginRequest;
import com.mohamedbakaryyattoura.backend_ticketing.dto.RegisterRequest;
import com.mohamedbakaryyattoura.backend_ticketing.entity.Departement;
import com.mohamedbakaryyattoura.backend_ticketing.entity.User;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceAlreadyExistsException;
import com.mohamedbakaryyattoura.backend_ticketing.exception.ResourceNotFoundException;
import com.mohamedbakaryyattoura.backend_ticketing.exception.UnauthorizedException;
import com.mohamedbakaryyattoura.backend_ticketing.repository.DepartementRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.UserRepository;
import com.mohamedbakaryyattoura.backend_ticketing.security.JwtTokenProvider;
import com.mohamedbakaryyattoura.backend_ticketing.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional

public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final DepartementRepository departementRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        log.info("Tentative de connexion pour l'utilisateur : {}", loginRequest.getEmail());

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getMotDePasse()
                    )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = tokenProvider.generateToken(authentication);

            User user = userRepository.findByEmail(loginRequest.getEmail())
                    .orElseThrow(() -> new ResourceNotFoundException("User", "email", loginRequest.getEmail()));

            log.info("Connexion réussie pour l'utilisateur : {}", loginRequest.getEmail());

            return AuthResponse.builder()
                    .token(jwt)
                    .type("Bearer")
                    .id(user.getId())
                    .email(user.getEmail())
                    .nomComplet(user.getNomComplet())
                    .role(user.getRole())
                    .departementId(user.getDepartement().getId())
                    .departementNom(user.getDepartement().getNom())
                    .build();

        } catch (AuthenticationException e) {
            log.error("Échec de la connexion pour l'utilisateur : {}", loginRequest.getEmail());
            throw new UnauthorizedException("Email ou mot de passe incorrect");
        }
    }

    @Override
    public AuthResponse register(RegisterRequest registerRequest) {
        log.info("Tentative d'inscription pour l'utilisateur : {}", registerRequest.getEmail());

        // Vérifier si l'email existe déjà
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new ResourceAlreadyExistsException("User", "email", registerRequest.getEmail());
        }

        // Vérifier si le département existe
        Departement departement = departementRepository.findById(registerRequest.getDepartementId())
                .orElseThrow(() -> new ResourceNotFoundException("Departement", "id", registerRequest.getDepartementId()));

        // Créer le nouvel utilisateur
        User user = User.builder()
                .nom(registerRequest.getNom())
                .prenom(registerRequest.getPrenom())
                .email(registerRequest.getEmail())
                .motDePasse(passwordEncoder.encode(registerRequest.getMotDePasse()))
                .telephone(registerRequest.getTelephone())
                .role(registerRequest.getRole())
                .actif(true)
                .departement(departement)
                .build();

        User savedUser = userRepository.save(user);

        // Authentifier automatiquement l'utilisateur
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        registerRequest.getEmail(),
                        registerRequest.getMotDePasse()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        log.info("Inscription réussie pour l'utilisateur : {}", registerRequest.getEmail());

        return AuthResponse.builder()
                .token(jwt)
                .type("Bearer")
                .id(savedUser.getId())
                .email(savedUser.getEmail())
                .nomComplet(savedUser.getNomComplet())
                .role(savedUser.getRole())
                .departementId(savedUser.getDepartement().getId())
                .departementNom(savedUser.getDepartement().getNom())
                .build();
    }


}
