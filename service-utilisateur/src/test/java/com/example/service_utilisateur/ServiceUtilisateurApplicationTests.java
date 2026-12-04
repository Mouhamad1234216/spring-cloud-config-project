package com.example.service_utilisateur;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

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
class ServiceUtilisateurApplicationTests {

    @Test
    void contextLoads() {
    }
}