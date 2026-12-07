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
| `DB_USERNAME` | `root` | MySQL username |
| `DB_PASSWORD` | (required) | MySQL password |

Set `DB_PASSWORD` in your shell or IDE run configuration. For example, in PowerShell:

```powershell
$env:DB_PASSWORD = "your-local-mysql-password"
```

To use a different database or account, set `DB_URL` and `DB_USERNAME` too. Do not commit real credentials or local `.env` files.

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
