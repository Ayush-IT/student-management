# Student Management

A Spring Boot REST API for creating, listing, retrieving, updating, and deleting student records. Student data is stored in MySQL through Spring Data JPA.

See [CONTRIBUTING.md](CONTRIBUTING.md) for the feature branch, testing, and merge workflow, and [CHANGELOG.md](CHANGELOG.md) for implementation stages and learnings.

## Requirements

- Java 21
- MySQL

## Configure the database

Create the database before starting the application:

```sql
CREATE DATABASE student_management_db;
```

The application uses these environment variables:

| Variable | Default | Purpose |
| --- | --- | --- |
| `DB_URL` | `jdbc:mysql://localhost:3306/student_management_db` | JDBC connection URL |
| `DB_USERNAME` | (required) | MySQL username |
| `DB_PASSWORD` | (required) | MySQL password |

### Local development

Spring Boot imports an optional `.env` file from the project root. Create it from the checked-in example:

```powershell
Copy-Item .env.example .env
```

Edit `.env` with your local MySQL URL, username, and password. IntelliJ's `StudentManagementApplication` configuration uses the project root as its working directory, so the file is loaded when you run or debug the app. Keep real credentials in `.env`; Git ignores it. Do not put database credentials in `application.properties` or IntelliJ's shared run configuration.

For deployment, do not deploy `.env`. Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` as environment variables through the hosting platform's secret or environment configuration. Environment variables override values from `.env`, so the same `application.properties` works locally and in deployment.

## Run

From the project root, run the Maven wrapper:

```powershell
.\mvnw.cmd spring-boot:run
```

The API listens on `http://localhost:8080` by default. Swagger UI is available at `http://localhost:8080/swagger-ui/index.html`.

## API

All endpoints use `/api/students`:

| Method | Path | Description |
| --- | --- | --- |
| `POST` | `/api/students` | Create a student |
| `GET` | `/api/students` | List all students |
| `GET` | `/api/students/{id}` | Get a student by ID |
| `PUT` | `/api/students/{id}` | Update a student |
| `DELETE` | `/api/students/{id}` | Delete a student |

Student creation and updates require nonblank names and department, a valid email up to 150 characters, and an age from 16 through 100. Name and department values are limited to 100 characters.

Invalid fields and malformed JSON return `400 Bad Request`; a missing student returns `404 Not Found`; and a duplicate email returns `409 Conflict`. Error responses are JSON, with validation errors keyed by field name.

Example request body:

```json
{
  "firstName": "Ada",
  "lastName": "Lovelace",
  "email": "ada@example.com",
  "age": 20,
  "department": "Computer Science"
}
```
