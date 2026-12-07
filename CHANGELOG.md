# Changelog

This file tracks completed project stages, including what was implemented and what was learned. Add an entry when a meaningful task is complete, before merging its branch into `main`.

## Unreleased

### Planned

- Record upcoming features here when they are selected for development.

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
