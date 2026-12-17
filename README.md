# Gestion centralisée de la configuration avec Spring Cloud Config

## 1. Présentation du projet

Ce projet consiste à mettre en place une solution de gestion centralisée de la configuration de plusieurs microservices à l'aide de **Spring Cloud Config**.

L'objectif est de centraliser les fichiers de configuration dans un dépôt Git afin de faciliter leur gestion, leur modification et leur mise à jour sans devoir modifier individuellement chaque microservice.

Le projet comprend un serveur de configuration, deux microservices et une solution de supervision basée sur Prometheus et Grafana.

## 2. Objectifs

Les principaux objectifs sont :

- Centraliser les configurations des applications.
- Séparer les configurations selon les environnements (dev, test et prod).
- Permettre la mise à jour dynamique de certaines configurations sans redémarrage des services.
- Sécuriser l'accès au serveur de configuration.
- Superviser l'état et les métriques des applications.
- Automatiser le déploiement des différents composants avec Docker Compose.

## 3. Architecture du projet

Le système est constitué des composants suivants :

| Composant | Rôle | Port |
|---|---|---|
| Config Server | Serveur central de configuration | 8888 |
| Service Utilisateur | Gestion des informations utilisateur | 8081 |
| Service Commande | Gestion des commandes | 8082 |
| Prometheus | Collecte des métriques | 9090 |
| Grafana | Visualisation et supervision | 3000 |

Les ports 8081 et 8082 correspondent aux ports internes des conteneurs. Les accès depuis la machine hôte utilisent respectivement 8083 et 8084.

Le Config Server expose également son interface de supervision sur le port interne 8887.

### Schéma général

```text
                  Dépôt Git
               (config-repo)
                    |
                    v
             +--------------+
             | Config Server|
             |    :8888     |
             +--------------+
                    |
          +---------+---------+
          |                   |
          v                   v
 +----------------+  +----------------+
 | Service        |  | Service        |
 | Utilisateur    |  | Commande       |
 | :8081          |  | :8082          |
 +----------------+  +----------------+
          |                   |
          +---------+---------+
                    |
                    v
              Prometheus
                :9090
                    |
                    v
                Grafana
                 :3000
```

## 4. Technologies utilisées

- Java 21
- Spring Boot
- Spring Cloud Config
- Spring Security
- Spring Boot Actuator
- Micrometer
- Maven
- Docker
- Docker Compose
- Prometheus
- Grafana
- OpenAPI / Swagger
- Git

## 5. Structure du projet

```text
spring-cloud-config-project/
│
├── .github/
│   └── workflows/
│
├── config-repo/
│   ├── service-utilisateur.yml
│   ├── service-utilisateur-dev.yml
│   ├── service-utilisateur-test.yml
│   ├── service-utilisateur-prod.yml
│   └── service-commande.yml
│
├── config-server/
│   ├── src/
│   ├── Dockerfile
│   ├── .env.example
│   ├── README.md
│   ├── docs/
│   │   ├── architecture.md
│   │   ├── backlog.md
│   │   └── rapport-securite.md
│   └── pom.xml
│
├── service-utilisateur/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── service-commande/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── prometheus/
│   ├── prometheus.yml
│   └── secrets/
│
├── docker-compose.yml
├── .gitignore
└── README.md
```

## 6. Prérequis

Avant de lancer le projet, il faut disposer des outils suivants :

- JDK 21.
- Docker Desktop.
- Docker Compose.
- Git.
- Un éditeur de code tel que Visual Studio Code.

Vérifier les installations :

```powershell
java -version
docker --version
docker compose version
git --version
```

## 7. Configuration du projet

### 7.1. Préparation des variables d'environnement

Les identifiants sont externalisés afin d'éviter de stocker les mots de passe directement dans les fichiers de configuration.

Le fichier `.env.example`, situé dans le dossier `config-server`, sert de modèle.

Depuis la racine du projet, créer le fichier `.env` :

```powershell
Copy-Item .\config-server\.env.example .\.env
```

Ouvrir ensuite le fichier `.env` et remplacer les valeurs fictives par les identifiants souhaités.

Les variables nécessaires sont :

```env
CONFIG_SERVER_USERNAME=configadmin
CONFIG_SERVER_PASSWORD=VOTRE_MOT_DE_PASSE

SERVICE_USER_USERNAME=utilisateuradmin
SERVICE_USER_PASSWORD=VOTRE_MOT_DE_PASSE

SERVICE_COMMANDE_USERNAME=commandeadmin
SERVICE_COMMANDE_PASSWORD=VOTRE_MOT_DE_PASSE

GRAFANA_ADMIN_PASSWORD=VOTRE_MOT_DE_PASSE
```

Les valeurs ci-dessus sont des exemples. Utiliser des mots de passe personnels suffisamment robustes.

**Important :** le fichier `.env` ne doit jamais être envoyé sur GitHub ou GitLab. Il est exclu du dépôt grâce au fichier `.gitignore`.

### 7.2. Dépôt de configuration

Le dossier `config-repo` contient les fichiers de configuration des microservices.

Il est utilisé comme dépôt Git local par Spring Cloud Config.

La branche utilisée est :

```text
main
```

Les fichiers de configuration sont organisés par application et par environnement.

Exemples :

- `service-utilisateur.yml`
- `service-utilisateur-dev.yml`
- `service-utilisateur-test.yml`
- `service-utilisateur-prod.yml`
- `service-commande.yml`

## 8. Lancement du projet

Depuis le répertoire principal :

```powershell
docker compose up --build -d
```

Cette commande construit les images nécessaires et démarre les différents conteneurs en arrière-plan.

Vérifier leur état :

```powershell
docker compose ps
```

Afficher les journaux :

```powershell
docker compose logs -f
```

Pour consulter les journaux d'un composant particulier :

```powershell
docker compose logs -f config-server
```

Remplacer `config-server` par `service-utilisateur` ou `service-commande` selon le besoin.

## 9. Accès aux applications

Une fois les conteneurs démarrés, les services sont accessibles aux adresses suivantes :

| Application | Adresse |
|---|---|
| Config Server | http://localhost:8889 |
| Service Utilisateur | http://localhost:8083 |
| Service Commande | http://localhost:8084 |
| Prometheus | http://localhost:9090 |
| Grafana | http://localhost:3000 |

Les microservices proposent également des interfaces Swagger :

- Service Utilisateur : http://localhost:8083/swagger-ui/index.html
- Service Commande : http://localhost:8084/swagger-ui/index.html

Les endpoints applicatifs `/informations` permettent de consulter les informations configurées pour chaque service.

Certains endpoints sont protégés par authentification.

## 10. Mise à jour dynamique de la configuration

Le projet utilise Spring Cloud Config et Spring Cloud Actuator pour permettre le rafraîchissement dynamique des propriétés prises en charge.

Le principe est le suivant :

1. Modifier une propriété dans le dépôt `config-repo`.
2. Enregistrer et valider la modification dans Git.
3. Déclencher le rafraîchissement du microservice concerné.
4. Vérifier les nouvelles valeurs retournées par son endpoint `/informations`.

Exemple de requête de rafraîchissement :

```http
POST http://localhost:8083/actuator/refresh
```

Pour le service Commande :

```http
POST http://localhost:8084/actuator/refresh
```

Ces endpoints nécessitent une authentification. Le rafraîchissement dépend également de la configuration et des propriétés effectivement prises en charge par les services.

## 11. Supervision et observabilité

### 11.1. Prometheus

Prometheus collecte les métriques exposées par les applications via Spring Boot Actuator et Micrometer.

Les endpoints de métriques sont :

```text
/actuator/prometheus
```

L'interface Prometheus est accessible à l'adresse :

http://localhost:9090

La requête suivante permet de vérifier la disponibilité des cibles :

```promql
up
```

Une valeur égale à `1` indique qu'une cible est joignable lors de la collecte.

### 11.2. Grafana

Grafana permet de visualiser les métriques collectées par Prometheus à travers des tableaux de bord.

Interface :

http://localhost:3000

La source de données Prometheus est configurée avec l'adresse interne Docker :

```text
http://prometheus:9090
```

Le mot de passe administrateur est fourni par la variable d'environnement `GRAFANA_ADMIN_PASSWORD`.

## 12. Tests

Les tests automatisés peuvent être exécutés dans chaque module Maven.

Exemple pour le Config Server :

```powershell
cd config-server
.\mvnw.cmd test
```

Pour le service Utilisateur :

```powershell
cd ..\service-utilisateur
.\mvnw.cmd test
```

Pour le service Commande :

```powershell
cd ..\service-commande
.\mvnw.cmd test
```

Les tests permettent notamment de vérifier le fonctionnement des composants et des endpoints développés.

Lors des dernières vérifications du projet, la suite de tests comportait cinq tests réussis.

## 13. Sécurité

Plusieurs mécanismes de sécurité ont été intégrés :

- Authentification Basic Auth pour protéger le Config Server.
- Protection des endpoints Actuator par authentification.
- Utilisation de variables d'environnement pour les identifiants.
- Exclusion du fichier `.env` du dépôt Git.
- Exclusion du dossier `prometheus/secrets/` du suivi Git.
- Authentification des microservices auprès du serveur de configuration.

Des améliorations restent possibles, notamment l'utilisation de HTTPS, d'un gestionnaire de secrets et le renforcement des règles d'autorisation.

Le détail des mesures est disponible dans :

```text
config-server/docs/rapport-securite.md
```

## 14. Arrêt du projet

Pour arrêter les conteneurs :

```powershell
docker compose down
```

Pour arrêter les conteneurs et supprimer également les volumes :

```powershell
docker compose down -v
```

Attention : la deuxième commande supprime les volumes Docker, notamment les données persistantes de Grafana.

## 15. Documentation complémentaire

Les documents suivants complètent ce README :

- `config-server/docs/architecture.md` : présentation de l'architecture.
- `config-server/docs/backlog.md` : organisation des fonctionnalités et des tâches.
- `config-server/docs/rapport-securite.md` : présentation des mesures de sécurité.

## 16. Conclusion

Ce projet met en œuvre une architecture basée sur Spring Cloud Config permettant de centraliser la configuration de plusieurs microservices.

L'intégration de Docker Compose facilite le déploiement des composants, tandis que Prometheus et Grafana apportent des moyens de supervision et de suivi des applications.

Cette réalisation permet de mettre en pratique plusieurs concepts liés aux architectures microservices, à la gestion centralisée des configurations, à la sécurité et à l'observabilité.