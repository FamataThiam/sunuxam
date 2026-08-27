# SunuXam

Application de gestion de concours de recrutement, développée dans le cadre de l'examen de Licence 3 Génie Logiciel à l'ISI.

"SunuXam" signifie "Notre Savoir" en Wolof.

## Description

L'application permet de digitaliser la gestion d'un concours : inscription des candidats, dépôt de dossier, saisie des notes et publication des résultats. Il y a deux types d'utilisateurs : les candidats et les administrateurs.

## Stack technique

**Backend**
- Java 21 / Spring Boot 4
- Spring Security + JWT
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven

**Frontend**
- Angular 22
- TailwindCSS v4
- TypeScript

## Fonctionnalités

Côté candidat :
- Inscription / connexion
- Consultation des concours ouverts
- Dépôt de candidature
- Upload de pièces justificatives (CV, photo, diplôme)
- Suivi du statut de la candidature
- Consultation des résultats (une fois publiés)

Côté administrateur :
- Gestion des concours et des épreuves
- Suivi des candidatures et changement de statut
- Saisie des notes par épreuve
- Calcul et publication des résultats

## Installation

### Prérequis
- Java 21+
- Node.js 20+ et Angular CLI
- PostgreSQL
- Maven (ou utiliser le wrapper `./mvnw` inclus)

### Backend

1. Créer une base PostgreSQL nommée `sunuxam_db`
2. Se placer dans le dossier `backend/`
3. Configurer `src/main/resources/application.properties` avec vos identifiants PostgreSQL :
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/sunuxam_db
spring.datasource.username=postgres
spring.datasource.password=votre_mot_de_passe
```
4. Lancer l'application :
```bash
./mvnw spring-boot:run
```
Le backend démarre sur `http://localhost:8080`.

Un compte administrateur est créé automatiquement au premier démarrage :
- Email : `admin@sunuxam.sn`
- Mot de passe : `admin123`

### Frontend

1. Se placer dans le dossier `frontend/`
2. Installer les dépendances :
```bash
npm install
```
3. Lancer l'application :
```bash
ng serve
```
Le frontend démarre sur `http://localhost:4200`.

## Documentation API

Une fois le backend lancé, la documentation Swagger est disponible sur :
`http://localhost:8080/swagger-ui/index.html`

## Auteur

Famata Thiam — Licence 3 Génie Logiciel, ISI Dakar
