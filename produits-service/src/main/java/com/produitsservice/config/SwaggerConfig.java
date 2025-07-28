package com.produitsservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI fixifyProduitsOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("Fixify Produits Service API")
                        .description("API pour la gestion des produits dans le marketplace Fixify")
                        .version("v1.0")
                        .contact(new Contact()
                                .name("Équipe Fixify")
                                .email("support@fixify.com")
                                .url("https://fixify.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://springdoc.org")));
    }
}
