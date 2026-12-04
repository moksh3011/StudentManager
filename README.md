# Student Management System

A Java backend project that exposes REST APIs for managing student records. The application uses Spring Boot and Spring Data JPA to persist student data in PostgreSQL.

## Features

- Create student records.
- Retrieve all student records.
- Find a student by roll number or name (case-insensitive).
- Update student details using PUT.
- Partially update student details using PATCH.
- Delete student records by roll number or name.
- Persist records in PostgreSQL using Spring Data JPA.
- Separate controller, service, repository, entity, and DTO layers.

## Tech Stack

- Java
- Spring Boot
- Spring Web MVC (REST APIs)
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven
- Lombok
- Postman (manual API testing)

## Project Structure

```text
src/
└── main/
    ├── java/org/example/
    │   ├── Student.java
    │   ├── StudentRepository.java
    │   ├── StudentManagerAppliation.java
    │   ├── controller/
    │   │   └── StudentController.java
    │   ├── dto/
    │   │   └── StudentUpdateRequests.java
    │   └── service/
    │       └── StudentService.java
    └── resources/
        └── application.properties
```

## Prerequisites

- A JDK compatible with the Java version configured in `pom.xml`
- Maven
- PostgreSQL

## Setup and Run

1. Clone the repository and switch to the Spring Boot branch:

   ```bash
   git clone https://github.com/moksh3011/StudentManager.git
   cd StudentManager
   git switch spring-boot-upgrade
   ```

2. Create a PostgreSQL database named `studentdb`.

3. Set the database password as an environment variable. The application reads it from `DB_PASSWORD`; the password is intentionally not stored in the repository.

   Linux/macOS:
   ```bash
   export DB_PASSWORD='your_postgresql_password'
   ```

   Windows PowerShell:
   ```powershell
   $env:DB_PASSWORD = "your_postgresql_password"
   ```

4. Check `src/main/resources/application.properties` and update the database URL or username if your local PostgreSQL setup differs.

5. Start the application:

   ```bash
   mvn spring-boot:run
   ```

The API will be available at `http://localhost:8080`.

## API Endpoints

All endpoints use the `/api` base path.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/allStudents` | Retrieve all students |
| GET | `/api/studentById/{rollNo}` | Retrieve a student by roll number |
| GET | `/api/studentByName/{name}` | Retrieve a student by name (case-insensitive) |
| POST | `/api/addStudent` | Add a student |
| PUT | `/api/updateRecords/{rollNo}` | Update a student's name and marks |
| PATCH | `/api/updateStudent/{rollNo}` | Partially update a student's name and/or marks |
| DELETE | `/api/delById/{rollNo}` | Delete a student by roll number |
| DELETE | `/api/delByName/{name}` | Delete a student by name (case-insensitive) |

### Example request body

Use this JSON body with `POST /api/addStudent`:

```json
{
  "name": "Aarav",
  "rollNo": 101,
  "marks": 87.5
}
```

For `PUT /api/updateRecords/{rollNo}`, send the fields to be updated (`name` and `marks`). For `PATCH /api/updateStudent/{rollNo}`, send only the field or fields you want to change. For example:

```json
{
  "marks": 91.0
}
```

## Configuration and Security

The database password is supplied through the `DB_PASSWORD` environment variable and should not be committed to source control. Keep your own database credentials private.

## Current Scope

This project focuses on CRUD operations, REST API design, layered application structure, and relational database persistence. Authentication, authorization, automated test coverage, and request validation are not currently documented as implemented features.
