# Changelog

This file tracks completed project stages, including what was implemented and what was learned. Add an entry when a meaningful task is complete, before merging its branch into `main`.

## Unreleased

### Planned

- Record upcoming features here when they are selected for development.

## 2026-12-08

### Implemented

- Added student input validation for required names and department, email format and length, field lengths, and age range.
- Added consistent REST error responses for validation failures, malformed JSON, missing students, and database constraint conflicts.
- Added HTTP integration tests using an isolated H2 in-memory database, so the test suite does not require local MySQL credentials.
- Added optional project-root `.env` loading for local credentials, an `.env.example` template, and setup guidance for local and deployed environments.

### Learned

- `@Valid` applies Bean Validation constraints to both create and update request bodies before the controller calls the service.
- A global `@RestControllerAdvice` can map application and request errors to clear HTTP status codes and JSON responses.
- H2 provides an isolated test database for HTTP tests while production continues to use MySQL.

### Verification

- `mvnw test`: 7 tests passed, 0 failures, 0 errors.

## 2026-12-08 — Student DTOs

### Implemented

- Added `StudentRequest` and `StudentResponse` DTOs for the REST API.
- Updated create, list, get, and update endpoints to accept or return DTOs, keeping the JPA entity out of API responses.
- Moved request validation to `StudentRequest`, including limits matching the database column sizes.

### Learned

- Request and response DTOs separate the API contract from the persistence entity.
- Mapping at the controller boundary lets the service continue to operate on JPA entities while API clients exchange DTOs.

### Verification

- Tests not run, as requested.

## 2026-12-07

### Implemented

- Established the initial Student Management REST API with Spring Boot, Java 21, Spring Data JPA, and MySQL.
- Added endpoints to create, list, retrieve, update, and delete students.
- Moved the database password to the `DB_PASSWORD` environment variable and documented local setup in the README.
- Added a feature branch workflow for focused changes, meaningful commits, checks before merging, GitHub pushes, and changelog updates.

### Learned

- Spring Data JPA maps the student entity to MySQL and provides the repository layer used by the service.
- Spring Boot reads datasource configuration from `application.properties`, where environment placeholders keep local credentials out of source control.
- Isolating each major concept on a branch makes it easier to review and keep `main` stable.
