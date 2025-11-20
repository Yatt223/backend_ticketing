package com.mohamedbakaryyattoura.backend_ticketing.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;


import java.time.Clock;

@Configuration

public class ApplicationConfig {
    /**
     * Bean pour l'encodage des mots de passe
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Bean pour la gestion du temps (facilite les tests)
     */
    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }


}
