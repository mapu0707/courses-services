package com.devsenior.courses_services.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class OpenApiConfiguration {
    
    @Bean
    OpenAPI openApi(){
        return new OpenAPI()
        .info(new Info()
        .title("API de gestion de cursos academicos")
        .description("Sistema completo de gestion de cursos para una universidad vitual")
        .version("v1.0")
        .contact(new Contact()
            .name("Maria Paula Rojas")
            .email("mariaprojas951@gmail.com")
            .url("http://devseniorcode.com"))
            .license(new License()
                .name("mit licence")
                .url("https://licence")))
        .servers(List.of(
            new Server().url("http://localhost:8080").description("Entorno de desarrollo")
        ));
    }
}
