# Books App

![Java](https://img.shields.io/badge/java-21-blue)
![Spring Boot](https://img.shields.io/badge/spring_boot-3.2.0-brightgreen)

## Project Description
This project is a Spring Boot application that provides apis for managed users, books and purchases books. It is designed to be easily containerized using Docker and supports running with a MySQL database.

---

## Tech Stack
- **Backend:** Java 21, Spring Boot 3
- **Build Tool:** Maven
- **Database:** MySQL
- **Containerization:** Docker & Docker Compose
- **Testing:** JUnit 5, Mockito

---

## How to Build
If compilation is required (e.g., on local machine):
```bash
# Navigate to project directory
cd books

# Build the project with Maven
mvn clean package
```
---

## How to Run

1. Run Locally
```bash
# Run using Maven
mvn spring-boot:run

# Or run the packaged jar
java -jar target/my-spring-boot-app-0.0.1-SNAPSHOT.jar
```

2. Run Test
```bash
# Run all unit
mvn test
```

3. Run Database Migration (auto when running if spring.enabled.flyway= true)
```bash
# Execute Flyway migrations
mvn flyway:migrate
```

4. Run with docker compose
```bash
docker-compose up --build
```

## API Endpoints
| Method | Endpoint                       | Description           |
|--------|--------------------------------|-----------------------|
| POST   | /api/auth/login                | Login                 |
| POST   | /api/users/register            | Register new user     |
| PUT    | /api/users/{id}/manage-profile | Manage user profile   |
| GET    | /api/books                     | Get all books         |
| POST   | /api/books                     | Create new book       |
| PUT    | /api/books/{id}                | Update book           |
| DELETE | /api/books/{id}                | Delete book           |
| POST   | /api/transaction/purchase      | Purchase books        |
| GET    | /api/transaction/history       | Get history purchases |

---

## Access Endpoints
OpenApi/Swagger -> http://localhost:8080/api/swagger-ui/index.html