package com.example.service_commande;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "CONFIG_SERVER_USERNAME=test",
    "CONFIG_SERVER_PASSWORD=test",
    "SERVICE_COMMANDE_USERNAME=test",
    "SERVICE_COMMANDE_PASSWORD=test",
    "application.name=Service Commande",
    "application.message=Message de test",
    "application.devise=FCFA"
})
class ServiceCommandeApplicationTests {

    @Test
    void contextLoads() {
    }
}