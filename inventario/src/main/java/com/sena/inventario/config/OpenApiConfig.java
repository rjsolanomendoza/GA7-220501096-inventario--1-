package com.sena.inventario.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuración de OpenAPI / Swagger UI.
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Gestión de Inventario - API REST")
                        .description("Proyecto SENA GA7-220501096 | Java 25 + Spring Boot 3.2")
                        .version("1.0.0")
                        .contact(new Contact().name("SENA Aprendiz").email("aprendiz@sena.edu.co")))
                .servers(List.of(new Server().url("http://localhost:8080/api").description("Servidor de Desarrollo")));
    }
}
