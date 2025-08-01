package com.livreursservice.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Livreurs Service API")
                        .description("API for managing products and images")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("livreur-service")
                                .email("livreurs@fixify.com")
                                .url("https://fixify.com"))
                        .license(new License()
                                .name("Fixify License")
                                .url("https://fixify.com/license")));
    }
}