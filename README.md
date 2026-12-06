# Task Manager — Spring Boot + Angular

[![CI - Build and Test](https://github.com/mickael-thenot/task-manager-spring-angular/actions/workflows/ci.yml/badge.svg)](https://github.com/mickael-thenot/task-manager-spring-angular/actions/workflows/ci.yml)

Application fullstack de gestion de tâches collaborative.

## 🎯 Objectif

Construire une API REST robuste avec Spring Boot et une interface utilisateur moderne avec Angular, en respectant les bonnes pratiques de développement (tests unitaires, Docker, CI/CD).

## 🛠 Stack Technique

### Backend
- **Java 21** (LTS)
- **Spring Boot 3.4.2**
- **Spring Web** (API REST)
- **Spring Data JPA** (accès aux données)
- **Spring Security** (sécurité, JWT à venir)
- **PostgreSQL 16** (base de données)
- **Springdoc OpenAPI (Swagger)** (documentation de l'API)
- **JUnit 5 & Mockito** (tests unitaires)
- **Maven** (gestion des dépendances)

### Frontend (fonctionnel)
- **Angular** (dernière version)
- **TypeScript**
- **RxJS** / **HttpClient**

### DevOps
- **Docker** & **Docker Compose** (conteneurisation complète : Frontend, Backend, Base de données)
- **Nginx** (serveur web pour le frontend en production)
- **GitHub Actions** (CI/CD : build et tests automatiques à chaque push)

## 🏗 Architecture du Backend

Le backend suit une architecture en couches classique (Layered Architecture) :

- `controller` : Points d'entrée de l'API REST.
- `dto` : Data Transfer Objects (requêtes et réponses).
- `entity` : Modèle de données JPA.
- `repository` : Interfaces Spring Data JPA.
- `service` : Logique métier.
- `config` : Configuration de l'application (Sécurité, Swagger).

## ✨ Fonctionnalités implémentées

### Backend
- ✅ **CRUD complet pour les Projets** (`GET`, `POST`, `PUT`, `DELETE`)
- ✅ **CRUD complet pour les Tâches** (`GET`, `POST`, `PUT`, `DELETE`)
- ✅ Gestion des erreurs (404 Not Found)
- ✅ Validation des données (`@Valid`)
- ✅ Tests unitaires (7 tests pour les services avec JUnit 5 et Mockito)
- ✅ Documentation Swagger UI générée automatiquement
- ✅ Configuration CORS pour autoriser les requêtes depuis Angular

### Frontend (Angular)
- ✅ Initialisation du projet Angular
- ✅ Création des modèles (Interfaces `Project`, `Task`)
- ✅ Service `ProjectService` et `TaskService` pour communiquer avec l'API REST
- ✅ Affichage de la liste des projets avec récupération dynamique des données (HttpClient)
- ✅ **Formulaire de création de projet** (avec `ReactiveFormsModule` et validation)
- ✅ **Affichage de la liste des tâches** avec badges de priorité et de statut
- ✅ **Formulaire de création de tâche** (avec sélection du projet associé)
- ✅ **CI/CD** (GitHub Actions)
- ✅ **Dockerisation complète** (Frontend + Backend + DB)
- ⏳ Authentification (JWT)

## 🚀 Lancer le projet en local

### Prérequis
- Docker Desktop

### Lancer l'application complète (Frontend + Backend + Base de données)

À la racine du projet, lancez :
```bash
docker compose up -d --build