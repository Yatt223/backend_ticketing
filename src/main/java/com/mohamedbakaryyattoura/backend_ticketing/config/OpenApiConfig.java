package com.mohamedbakaryyattoura.backend_ticketing.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration

public class OpenApiConfig {
    @Value("${server.port:8080}")
    private String serverPort;

    @Bean
    public OpenAPI ticketingOpenAPI() {
        Server localServer = new Server();
        localServer.setUrl("http://localhost:" + serverPort + "/api");
        localServer.setDescription("Serveur de développement local");

        Contact contact = new Contact();
        contact.setEmail("contact@entreprise.com");
        contact.setName("Équipe Ticketing");
        contact.setUrl("https://www.entreprise.com");

        License license = new License()
                .name("MIT License")
                .url("https://choosealicense.com/licenses/mit/");

        Info info = new Info()
                .title("API Système de Gestion des Tickets")
                .version("1.0.0")
                .contact(contact)
                .description("API REST pour la gestion des tickets d'entreprise avec notifications WebSocket en temps réel")
                .termsOfService("https://www.entreprise.com/terms")
                .license(license);

        return new OpenAPI()
                .info(info)
                .servers(List.of(localServer));
    }

}
