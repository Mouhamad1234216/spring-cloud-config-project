# Architecture du projet — Spring Cloud Config

## 1. Vue d'ensemble

Le projet repose sur une architecture composée de trois applications Spring Boot :

- **Config Server** : serveur central chargé de fournir les configurations.
- **Service Utilisateur** : microservice qui récupère sa configuration depuis Config Server.
- **Service Commande** : microservice qui récupère également sa configuration depuis Config Server.

Les configurations sont stockées dans un dépôt Git local.

## 2. Schéma d'architecture

```mermaid
flowchart TB
    G["Dépôt Git local<br/>C:/config-repo"]
    CS["Config Server<br/>Spring Cloud Config<br/>Port 8888"]
    SU["Service Utilisateur<br/>Port 8081"]
    SC["Service Commande<br/>Port 8082"]

    G -->|"Lecture des fichiers YAML"| CS

    CS -->|"Chargement de configuration"| SU
    CS -->|"Chargement de configuration"| SC

    U1["Client / Utilisateur"]
    U2["Client / Commande"]

    U1 -->|"HTTP"| SU
    U2 -->|"HTTP"| SC

    SU -->|"POST /actuator/refresh"| SU
    SC -->|"POST /actuator/refresh"| SC
```

## 3. Fonctionnement

### Étape 1 : Stockage

Les fichiers de configuration sont enregistrés dans le dépôt Git local `C:/config-repo`.

### Étape 2 : Centralisation

Le Config Server consulte le dépôt Git et met les configurations à disposition des microservices via HTTP.

### Étape 3 : Consommation

Au démarrage, les microservices Service Utilisateur et Service Commande récupèrent leurs paramètres auprès du Config Server.

### Étape 4 : Modification dynamique

Lorsqu'un fichier de configuration est modifié et enregistré dans Git, le microservice concerné peut actualiser ses paramètres avec son endpoint Actuator `/refresh`, sans redémarrage.

L'annotation `@RefreshScope` permet aux composants concernés de prendre en compte les nouvelles valeurs.

## 4. Ports utilisés

| Application | Port |
|---|---:|
| Config Server | 8888 |
| Service Utilisateur | 8081 |
| Service Commande | 8082 |

## 5. Sécurité

Les échanges avec le Config Server sont protégés par authentification. Les endpoints Actuator sont également soumis à une authentification.

Les identifiants sont fournis à travers des variables d'environnement et ne doivent pas être enregistrés dans le dépôt Git.

## 6. Déploiement

Docker Compose permet de démarrer les trois applications dans des conteneurs distincts.

Le dépôt Git de configuration est monté dans le conteneur Config Server pour permettre la lecture des fichiers YAML.