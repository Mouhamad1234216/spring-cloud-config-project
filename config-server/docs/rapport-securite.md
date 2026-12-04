# Rapport de sécurité

## 1. Objectif
Présenter les mécanismes de sécurité mis en place dans le projet Spring Cloud Config.

## 2. Mesures mises en place
- Authentification Basic Auth pour protéger l'accès au Config Server.
- Protection des endpoints Actuator par authentification.
- Utilisation de variables d'environnement pour les identifiants.
- Fichier .env exclu du dépôt Git avec .gitignore.
- Fichier .env.example fourni avec des valeurs fictives.
- Communication entre les services et le Config Server avec authentification.

## 3. Vérifications effectuées
- Vérification du démarrage des trois conteneurs Docker.
- Vérification des endpoints OpenAPI des deux services.
- Exécution des tests automatisés : 5 tests réussis, aucune erreur.

## 4. Limites et améliorations
- Mettre en place HTTPS pour sécuriser les communications.
- Utiliser un gestionnaire de secrets en environnement de production.
- Réaliser des tests de sécurité plus approfondis.
- Renforcer les règles d'accès selon les besoins.

## 5. Conclusion
Le projet intègre des mécanismes élémentaires de protection des accès et de gestion des identifiants. Des améliorations restent nécessaires avant une utilisation en production.
