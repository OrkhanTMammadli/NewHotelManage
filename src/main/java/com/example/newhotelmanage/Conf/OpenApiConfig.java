package com.example.newhotelmanage.Conf;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hotel Management 2025")
                        .version("V.1.0.0.")
                        .description("Otelin İdarəetmə Tətbiqinin API sənədləşdirilməsi").contact(new Contact().name("Orkan T. Mammadli").email("orkhantmammadli@outlook.com")));
    }
}