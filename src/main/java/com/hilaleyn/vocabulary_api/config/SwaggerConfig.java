package com.hilaleyn.vocabulary_api.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI vocabularyApiOpenAPI() {
        String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("Vocabulary API Dokümantasyonu")
                        .version("1.0")
                        .description("Kelime öğrenme platformu için REST API endpoint'leri."))
                // Tüm endpoint'lere güvenlik zorunluluğu ekler
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                // Sağ üste Authorize butonunu ve JWT formatını ekler
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName, new SecurityScheme()
                                .name(securitySchemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }
}
