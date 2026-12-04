
package com.example.service_utilisateur;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI personnaliserDocumentation() {

        return new OpenAPI()
                .info(new Info()
                        .title("API - Service Utilisateur")
                        .description(
                            "API permettant de consulter les informations "
                            + "du microservice Utilisateur. "
                            + "Les paramètres de l'application sont récupérés "
                            + "depuis Spring Cloud Config."
                        )
                        .version("1.0.0"));
    }
}
