package com.mohamedbakaryyattoura.backend_ticketing.config;

import com.mohamedbakaryyattoura.backend_ticketing.entity.*;
import com.mohamedbakaryyattoura.backend_ticketing.repository.CategoryRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.DepartementRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.EntrepriseRepository;
import com.mohamedbakaryyattoura.backend_ticketing.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final EntrepriseRepository entrepriseRepository;
    private final DepartementRepository departementRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner loadData() {
        return args -> {

            if (entrepriseRepository.count() > 0) {
                log.info("Les données existent déjà, pas d’initialisation nécessaire.");
                return;
            }

            log.info("Initialisation des données de base...");

            // Créer une entreprise
            Entreprise entreprise = entrepriseRepository.save(
                    Entreprise.builder()
                            .nom("TechCorp")
                            .email("contact@techcorp.com")
                            .telephone("+221 33 123 45 67")
                            .adresse("Dakar, Sénégal")
                            .description("Entreprise de technologie et services")
                            .actif(true)
                            .build()
            );

            log.info("Entreprise créée: {}", entreprise.getNom());

            // Départements
            Departement deptIT = departementRepository.save(
                    Departement.builder()
                            .nom("IT")
                            .description("Département informatique")
                            .actif(true)
                            .entreprise(entreprise)
                            .build()
            );

            Departement deptRH = departementRepository.save(
                    Departement.builder()
                            .nom("Ressources Humaines")
                            .description("Département RH")
                            .actif(true)
                            .entreprise(entreprise)
                            .build()
            );

            Departement deptSupport = departementRepository.save(
                    Departement.builder()
                            .nom("Support Client")
                            .description("Service client")
                            .actif(true)
                            .entreprise(entreprise)
                            .build()
            );

            log.info("Départements créés: IT, RH, Support");

            // Utilisateurs
            userRepository.save(User.builder()
                    .nom("Admin")
                    .prenom("Super")
                    .email("admin@techcorp.com")
                    .motDePasse(passwordEncoder.encode("admin123"))
                    .telephone("+221 77 123 45 67")
                    .role(Role.ADMIN)
                    .actif(true)
                    .departement(deptIT)
                    .build()
            );

            userRepository.save(User.builder()
                    .nom("Manager")
                    .prenom("Jean")
                    .email("manager@techcorp.com")
                    .motDePasse(passwordEncoder.encode("manager123"))
                    .telephone("+221 77 234 56 78")
                    .role(Role.MANAGER)
                    .actif(true)
                    .departement(deptIT)
                    .build()
            );

            userRepository.save(User.builder()
                    .nom("Diallo")
                    .prenom("Amadou")
                    .email("user@techcorp.com")
                    .motDePasse(passwordEncoder.encode("user123"))
                    .telephone("+221 77 345 67 89")
                    .role(Role.USER)
                    .actif(true)
                    .departement(deptSupport)
                    .build()
            );

            log.info("Utilisateurs créés: Admin, Manager, User");

            // Catégories
            categoryRepository.save(Category.builder()
                    .nom("Bug")
                    .description("Problème technique à résoudre")
                    .couleur("#FF5733")
                    .actif(true)
                    .build()
            );

            categoryRepository.save(Category.builder()
                    .nom("Nouvelle fonctionnalité")
                    .description("Demande de fonctionnalité")
                    .couleur("#33C3FF")
                    .actif(true)
                    .build()
            );

            categoryRepository.save(Category.builder()
                    .nom("Support")
                    .description("Demande d'assistance")
                    .couleur("#FFC300")
                    .actif(true)
                    .build()
            );

            categoryRepository.save(Category.builder()
                    .nom("Maintenance")
                    .description("Opération de maintenance")
                    .couleur("#8E44AD")
                    .actif(true)
                    .build()
            );

            log.info("Catégories créées.");

            log.info("Initialisation des données terminée !");
        };
    }
}
