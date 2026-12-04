# Gestion centralisée de la configuration avec Spring Cloud Config

## 1. Présentation du projet

Ce projet consiste à mettre en place un système de gestion centralisée de la configuration de plusieurs microservices avec **Spring Cloud Config**.

L'objectif est de permettre aux applications de récupérer leur configuration depuis un serveur central, sans devoir intégrer directement leurs paramètres dans leur code source.

Le projet comprend trois applications :

- **Config Server** : centralise et distribue les configurations.
- **Service Utilisateur** : microservice consommant la configuration centralisée.
- **Service Commande** : deuxième microservice consommant également la configuration centralisée.

Les configurations sont stockées dans un dépôt Git local.

## 2. Architecture

```text
                 Dépôt Git local
                  C:/config-repo
                        |
                        v
              +--------------------+
              |    Config Server   |
              |     Port 8888      |
              +--------------------+
                   /          \
                  /            \
                 v              v
       +----------------+  +----------------+
       |Service         |  |Service         |
       |Utilisateur     |  |Commande        |
       |Port 8081       |  |Port 8082       |
       +----------------+  +----------------+
```

Les deux microservices récupèrent leurs paramètres auprès du Config Server.

## 3. Technologies utilisées

- Java 21
- Spring Boot
- Spring Cloud Config
- Spring Security
- Spring Boot Actuator
- SpringDoc OpenAPI / Swagger
- Maven
- Git
- Docker
- Docker Compose

## 4. Organisation des dossiers

```text
config-server/
│
├── src/
├── Dockerfile
├── docker-compose.yml
├── .env.example
├── .gitignore
├── pom.xml
└── README.md

service-utilisateur/
│
├── src/
├── Dockerfile
└── pom.xml

service-commande/
│
├── src/
├── Dockerfile
└── pom.xml

config-repo/
│
├── service-utilisateur.yml
├── service-utilisateur-dev.yml
├── service-utilisateur-test.yml
├── service-utilisateur-prod.yml
└── service-commande.yml
```

## 5. Prérequis

Avant de démarrer le projet, installer :

- JDK 21
- Git
- Docker Desktop
- Visual Studio Code (facultatif)

## 6. Configuration des variables d'environnement

Les identifiants ne doivent jamais être publiés dans le dépôt Git.

Créer un fichier `.env` à partir du modèle :

```powershell
Copy-Item .env.example .env
```

Modifier ensuite le fichier `.env` et remplacer les valeurs fictives par les identifiants souhaités.

Le fichier `.env` est exclu du suivi Git grâce au `.gitignore`.

## 7. Préparation du dépôt Git de configuration

Le dépôt de configuration est situé dans :

```text
C:\config-repo
```

Il contient les fichiers YAML utilisés par les microservices.

Vérifier que le dépôt est initialisé et que les configurations sont enregistrées :

```powershell
Set-Location C:\config-repo
git status
git log -1
```

Le dépôt doit contenir une branche `main` et les fichiers de configuration nécessaires.

## 8. Construction des images Docker

Construire les images des trois applications.

### Config Server

```powershell
Set-Location C:\config-server
docker build -t config-server:1.0 .
```

### Service Utilisateur

```powershell
Set-Location C:\service-utilisateur
docker build -t service-utilisateur:1.0 .
```

### Service Commande

```powershell
Set-Location C:\service-commande
docker build -t service-commande:1.0 .
```

## 9. Démarrage du projet

Revenir dans le dossier principal :

```powershell
Set-Location C:\config-server
```

Démarrer les trois conteneurs :

```powershell
docker compose up -d
```

Vérifier leur état :

```powershell
docker ps
```

Arrêter les conteneurs :

```powershell
docker compose down
```

## 10. Accès aux applications

| Application | Adresse |
|---|---|
| Config Server | http://localhost:8888 |
| Service Utilisateur | http://localhost:8081 |
| Service Commande | http://localhost:8082 |

Les points de terminaison suivants permettent de vérifier les informations des microservices :

- http://localhost:8081/informations
- http://localhost:8082/informations

### Documentation Swagger

- Service Utilisateur : http://localhost:8081/swagger-ui/index.html
- Service Commande : http://localhost:8082/swagger-ui/index.html

## 11. Gestion des profils

Le Service Utilisateur dispose de plusieurs profils :

- `dev` : développement
- `test` : tests
- `prod` : production

Chaque profil peut disposer de ses propres paramètres dans le dépôt Git.

## 12. Rafraîchissement dynamique

Le projet utilise Spring Boot Actuator et l'annotation `@RefreshScope` pour permettre aux microservices de prendre en compte les modifications de configuration sans redémarrage.

Après modification d'un fichier YAML, enregistrer la modification dans Git :

```powershell
Set-Location C:\config-repo
git add .
git commit -m "Mise à jour de la configuration"
```

Puis demander le rafraîchissement au microservice concerné :

```powershell
Invoke-RestMethod -Method Post `
  -Uri "http://localhost:8081/actuator/refresh" `
  -Headers $headers
```

Pour le Service Commande, utiliser :

```text
http://localhost:8082/actuator/refresh
```

L'accès à Actuator est protégé par authentification.

## 13. Tests automatisés

Les tests peuvent être exécutés séparément dans chaque projet :

```powershell
.\mvnw.cmd test
```

Résultats vérifiés pendant le développement :

| Projet | Tests | Échecs |
|---|---:|---:|
| Config Server | 1 | 0 |
| Service Utilisateur | 2 | 0 |
| Service Commande | 2 | 0 |
| **Total** | **5** | **0** |

## 14. Sécurité

Les mécanismes de sécurité comprennent :

- Authentification sur le Config Server.
- Authentification sur les endpoints Actuator.
- Identifiants transmis par variables d'environnement.
- Exclusion du fichier `.env` du dépôt Git.

## 15. Améliorations possibles

Les évolutions suivantes pourront être ajoutées :

- Mise en place d'une pipeline CI/CD.
- Tests de charge automatisés.
- Centralisation et visualisation des journaux.
- Tableau de bord d'observabilité.
- Gestion de profils supplémentaires pour le Service Commande.

## 16. Conclusion

Ce projet montre comment centraliser la configuration de plusieurs microservices avec Spring Cloud Config et un dépôt Git.

Il permet de simplifier la gestion des paramètres applicatifs, de séparer les configurations du code source et de mettre à jour dynamiquement les applications sans redémarrage.