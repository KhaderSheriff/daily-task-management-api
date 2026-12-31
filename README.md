# Daily Task Management API

A RESTful backend application built using Java and Spring Boot to manage daily tasks. The application provides APIs to create, retrieve, filter, complete, and delete tasks.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Bean Validation
- REST APIs

## Features

- Create new tasks
- Retrieve all tasks
- Filter tasks by priority (LOW, MEDIUM, HIGH)
- Mark tasks as completed
- Delete tasks
- Validate incoming requests
- Global exception handling

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tasks` | Create a task |
| GET | `/api/tasks` | Retrieve all tasks |
| GET | `/api/tasks?priority=HIGH` | Filter tasks by priority |
| PATCH | `/api/tasks/{id}/complete` | Mark a task as completed |
| DELETE | `/api/tasks/{id}` | Delete a task |

## Database

The application uses MySQL to store task information.

Configure the database connection using environment variables before running the application.

## Running the Project

1. Clone the repository.
2. Configure your MySQL database.
3. Set the database environment variables.
4. Run the application using Maven.

```bash
mvn spring-boot:run
```

The application runs on port 8080 by default.

## Learning Outcomes

- RESTful API development
- Layered architecture
- Constructor-based dependency injection
- DTO-based request and response handling
- Spring Data JPA
- Bean Validation
- Global exception handling
