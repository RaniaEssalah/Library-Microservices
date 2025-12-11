package com.library.book.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Book Service API")
                        .description("Book and Author Management Service for Library Management System")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Library Team")
                                .email("support@library.com")));
    }
}

