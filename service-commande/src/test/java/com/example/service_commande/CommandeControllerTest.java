
package com.example.service_commande;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "spring.config.import=optional:configserver:http://localhost:8888",
    "CONFIG_SERVER_USERNAME=test",
    "CONFIG_SERVER_PASSWORD=test",
    "SERVICE_COMMANDE_USERNAME=test",
    "SERVICE_COMMANDE_PASSWORD=test",
    "application.name=Service Commande",
    "application.message=Message de test",
    "application.devise=FCFA"
})
@AutoConfigureMockMvc
class CommandeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void afficherInformationsRetourneLesBonnesInformations() throws Exception {

        mockMvc.perform(get("/informations"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                    "Application : Service Commande\n" +
                    "Message : Message de test\n" +
                    "Devise : FCFA"
                ));
    }
}
