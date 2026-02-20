# Product Management API - Zest India Technical Evaluation

This is a Spring Boot REST API for managing products and items with JWT authentication.

## Tech Stack
- **Java 17**
- **Spring Boot 3.4.2**
- **Spring Security & JWT**
- **MySQL Database**
- **Docker & Docker Compose**
- **Swagger UI (OpenAPI)**

## How to Run the Project
1. Clone the repository.
2. Build the project using Maven: `mvn clean install`
3. Run the application: `mvn spring-boot:run`
4. Access Swagger UI at: `http://localhost:8080/swagger-ui.html`

## Docker Deployment
To run the entire setup (API + Database) using Docker:
```bash
docker-compose up --build