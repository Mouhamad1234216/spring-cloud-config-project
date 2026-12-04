# Backlog du projet — Spring Cloud Config

## Objectif
Mettre en place une gestion centralisée de la configuration de plusieurs microservices.

## User Stories

### US01 — Centraliser les configurations
En tant qu'administrateur, je veux stocker les configurations dans un dépôt Git afin de les gérer depuis un emplacement centralisé.

Priorité : Haute
Statut : Réalisé

### US02 — Distribuer les configurations
En tant que développeur, je veux que les microservices récupèrent leur configuration depuis Config Server afin d'éviter la duplication des paramètres.

Priorité : Haute
Statut : Réalisé

### US03 — Gérer plusieurs profils
En tant qu'administrateur, je veux disposer de configurations adaptées aux environnements dev, test et prod.

Priorité : Haute
Statut : Réalisé pour Service Utilisateur

### US04 — Sécuriser les accès
En tant qu'administrateur, je veux protéger l'accès au serveur de configuration et aux endpoints Actuator par authentification.

Priorité : Haute
Statut : Réalisé

### US05 — Actualiser la configuration sans redémarrage
En tant qu'administrateur, je veux actualiser les paramètres d'un microservice après une modification Git sans redémarrer l'application.

Priorité : Haute
Statut : Réalisé et testé

### US06 — Déployer les services avec Docker
En tant que développeur, je veux démarrer les trois applications avec Docker Compose afin de simplifier leur déploiement.

Priorité : Haute
Statut : Réalisé

### US07 — Documenter les API
En tant que développeur, je veux consulter la documentation des endpoints avec Swagger.

Priorité : Moyenne
Statut : Réalisé

### US08 — Automatiser l'intégration continue
En tant que développeur, je veux exécuter automatiquement les tests lors des modifications du code.

Priorité : Moyenne
Statut : À réaliser

### US09 — Mesurer les performances
En tant qu'administrateur, je veux effectuer des tests de charge afin d'évaluer le comportement des services.

Priorité : Moyenne
Statut : À réaliser

### US10 — Superviser les applications
En tant qu'administrateur, je veux disposer d'un tableau de bord d'observabilité pour suivre l'état des applications.

Priorité : Moyenne
Statut : À réaliser
