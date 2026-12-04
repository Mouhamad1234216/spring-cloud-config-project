
package com.example.service_commande;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.cloud.context.config.annotation.RefreshScope;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RefreshScope
@RestController
public class CommandeController {

    @Value("${application.name}")
    private String nomApplication;

    @Value("${application.message}")
    private String message;

    @Value("${application.devise}")
    private String devise;

    @Operation(
        summary = "Consulter les informations du service commande",
        description = "Retourne le nom de l'application, le message "
                    + "et la devise configurés via Spring Cloud Config."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200",
            description = "Informations récupérées avec succès")
    })
    @GetMapping("/informations")
    public String afficherInformations() {

        return "Application : " + nomApplication
                + "\nMessage : " + message
                + "\nDevise : " + devise;
    }
}
