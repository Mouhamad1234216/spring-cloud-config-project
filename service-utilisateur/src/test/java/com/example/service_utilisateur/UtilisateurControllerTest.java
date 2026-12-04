package com.example.service_utilisateur;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.hamcrest.Matchers.containsString;

@SpringBootTest(properties = {
    "spring.config.import=optional:configserver:http://localhost:8888",
    "spring.cloud.config.enabled=false",
    "spring.cloud.config.import-check.enabled=false",
    "CONFIG_SERVER_USERNAME=test",
    "CONFIG_SERVER_PASSWORD=test",
    "SERVICE_USER_USERNAME=test",
    "SERVICE_USER_PASSWORD=test",
    "application.name=Service Utilisateur",
    "application.message=Message de test",
    "application.devise=FCFA"
})
@AutoConfigureMockMvc
class UtilisateurControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void doitAfficherLesInformations() throws Exception {
        mockMvc.perform(get("/informations"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                    containsString("Service Utilisateur")
                ));
    }
}