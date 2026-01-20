package com.devsenior.dante.courses_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import java.util.List;

@Configuration
public class openApiConfiguration {
    
    @Bean
    OpenAPI openApi() {
        return new OpenAPI()
        .info(new Info()
        .title("API de gestion de cursos academicos")
        .description("Sistema completo de gestion de cursos academicos para una universidad virtual")
        .version("v0.0.1")
        .contact(new Contact()
         .name("Dante Kill")
        .email("dante@gmail")
        .url("https://github.com/DanteKill"))
        .license(new License()
        .name("MIT License")
        .url("https://opensource.org/licenses/MIT")))
        .servers(List.of(
            new Server().url("http://localhost:8080").description("Entorno de desarrolo"),
            new Server().url("http://api.coursos.devsenior.com.").description("Entorno de produccion")
        ));

}

}
