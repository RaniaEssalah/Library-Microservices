# Library Microservices - Système de Gestion de Bibliothèque

## Architecture

Ce projet implémente une architecture microservices pour un système de gestion de bibliothèque.

### Microservices

| Service | Port | Description |
|---------|------|-------------|
| Discovery Service | 8761 | Eureka Server - Registre des services |
| API Gateway | 8080 | Point d'entrée unique - Routage |
| Auth Service | 8081 | Authentification JWT |
| Book Service | 8082 | Gestion des Livres et Auteurs |
| Member Service | 8083 | Gestion des Membres |
| Loan Service | 8084 | Gestion des Emprunts |

### Entités

1. **Book** - Livre (id, title, isbn, publishedDate, authorId, availableCopies)
2. **Author** - Auteur (id, firstName, lastName, biography)
3. **Member** - Membre (id, firstName, lastName, email, phone, membershipDate)
4. **Loan** - Emprunt (id, bookId, memberId, loanDate, dueDate, returnDate, status)

### Communication

- **Synchrone** : Loan Service ↔ Book Service (vérification disponibilité, mise à jour stock)
- **Synchrone** : Loan Service ↔ Member Service (validation membre)

### Pattern DTO

Chaque service implémente le pattern DTO entre les couches :
- Controller (Présentation) ↔ Service (Métier) via DTOs
- Mappers avec MapStruct

### Sécurité JWT

- Authentification centralisée dans auth-service
- Tokens JWT pour sécuriser les endpoints
- Gateway filtre les requêtes non authentifiées

## Prérequis

- Java 17+
- Maven 3.8+
- Docker (optionnel)

## Démarrage

### 1. Lancer les services dans l'ordre

```bash
# 1. Discovery Service (Eureka)
cd discovery-service
mvn spring-boot:run

# 2. Auth Service
cd auth-service
mvn spring-boot:run

# 3. Book Service
cd book-service
mvn spring-boot:run

# 4. Member Service
cd member-service
mvn spring-boot:run

# 5. Loan Service
cd loan-service
mvn spring-boot:run

# 6. API Gateway
cd api-gateway
mvn spring-boot:run
```

### 2. Accès aux services

- Eureka Dashboard: http://localhost:8761
- API Gateway: http://localhost:8080

## Endpoints API

### Auth Service
- `POST /api/auth/register` - Inscription
- `POST /api/auth/login` - Connexion (retourne JWT)

### Book Service
- `GET /api/books` - Liste des livres
- `GET /api/books/{id}` - Détail d'un livre
- `POST /api/books` - Créer un livre
- `PUT /api/books/{id}` - Modifier un livre
- `DELETE /api/books/{id}` - Supprimer un livre
- `GET /api/authors` - Liste des auteurs
- `POST /api/authors` - Créer un auteur

### Member Service
- `GET /api/members` - Liste des membres
- `GET /api/members/{id}` - Détail d'un membre
- `POST /api/members` - Créer un membre
- `PUT /api/members/{id}` - Modifier un membre

### Loan Service
- `GET /api/loans` - Liste des emprunts
- `GET /api/loans/{id}` - Détail d'un emprunt
- `POST /api/loans` - Créer un emprunt
- `PUT /api/loans/{id}/return` - Retourner un livre
- `GET /api/loans/member/{memberId}` - Emprunts d'un membre

## Tests

```bash
# Compiler tous les modules
mvn clean install

# Lancer les tests
mvn test
```

## Technologies

- Spring Boot 3.2.0
- Spring Cloud 2023.0.0
- Spring Security + JWT
- Spring Data JPA
- H2 Database (dev)
- MapStruct
- Lombok
- OpenFeign (communication synchrone)

