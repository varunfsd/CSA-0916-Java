# AI Code Translator - Spring Boot Backend

Production-ready Java REST API for AI-powered source code translation and history tracking.

## Tech Stack
- Java 21+
- Spring Boot 3.2.5
- Spring Data JPA & Hibernate
- Flyway Database Migrations
- PostgreSQL & H2 In-Memory DB
- JUnit 5 & Mockito

## Local Execution
```bash
# Run unit tests
mvn test

# Run application locally with embedded H2 DB
mvn spring-boot:run
```

## REST API Endpoints
- `POST /api/translate`: Translates source code.
- `GET /api/translations`: Retrieves translation history.
- `GET /api/translations/{id}`: Retrieves single translation record.
- `DELETE /api/translations/{id}`: Deletes history item.
- `GET /api/languages`: Lists supported programming languages.
- `GET /api/examples/{language}`: Loads sample programs.
- `GET /api/health`: Health status of app & AI service.
