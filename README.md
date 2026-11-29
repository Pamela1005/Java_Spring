# Student Management System - Spring Boot & Hibernate

[![Deploy to Render](https://render.com/images/deploy-to-render-button.svg)](https://render.com/deploy?repo=https://github.com/Pamela1005/Java_Spring)

A full-stack ready RESTful API built with **Spring Boot 3**, **Hibernate ORM**, **Spring Data JPA**, and **H2 In-Memory Database**.

## Features

- **Hibernate ORM & JPA**: Entity-relationship mapping with automatic schema generation (`ddl-auto: update`).
- **Spring Data JPA**: Repository layer providing CRUD methods, derived query methods, and custom JPQL queries.
- **RESTful Endpoints**: Full CRUD with appropriate HTTP status codes (200, 201, 404).
- **H2 Visual Web Console**: Built-in visual database inspector accessible at `/h2-console`.
- **Cross-Origin Resource Sharing (CORS)**: Enabled for all origins (`@CrossOrigin(origins = "*")`) for seamless integration with frontend frameworks (React, Angular, Vue).
- **Render Ready**: Configured with dynamic port binding (`server.port=${PORT:8080}`), multi-stage Dockerfile, and `render.yaml`.

---

## Project Structure

```
├── Dockerfile                    # Multi-stage Docker build for cloud deployment (Render)
├── render.yaml                   # Render Blueprint Infrastructure as Code
├── .mvn/wrapper/                 # Maven wrapper binaries and configuration
├── mvnw / mvnw.cmd              # Maven wrapper executable scripts
├── pom.xml                      # Project dependencies and plugins
└── src/main/
    ├── java/com/example/demo/
    │   ├── model/
    │   │   └── Student.java              # Hibernate @Entity
    │   ├── repository/
    │   │   └── StudentRepository.java    # Spring Data JPA Repository
    │   ├── controller/
    │   │   └── StudentController.java    # REST API Endpoints
    │   └── StudentApplication.java       # Main entry point & data seeder
    └── resources/
        └── application.properties        # Database & Hibernate configurations
```

---

## Local Development

### Prerequisites
- Java 17+ or Java 21+ installed
- Maven (or use included `./mvnw`)

### Start Server
```bash
./mvnw spring-boot:run
```
*(On Windows Command Prompt or PowerShell: `.\mvnw.cmd spring-boot:run`)*

The server will start on port `8080`.

---

## Deploy to Render (Step-by-Step)

### Option A: Using Web Service (Recommended)
1. Go to [dashboard.render.com](https://dashboard.render.com/) and sign in.
2. Click **New +** -> **Web Service**.
3. Connect your GitHub repository: `https://github.com/Pamela1005/Java_Spring`.
4. Configure the settings:
   - **Name**: `student-spring-hibernate` (or any name you prefer)
   - **Language / Runtime**: `Docker` *(Render will automatically use the included `Dockerfile`)*
   - **Instance Type**: `Free`
5. Click **Deploy Web Service**. Render will build and deploy your containerized Spring Boot app!

### Option B: Using Render Blueprint
1. Go to [dashboard.render.com/blueprints](https://dashboard.render.com/blueprints).
2. Click **New Blueprint Instance**.
3. Select `Pamela1005/Java_Spring`.
4. Render will read `render.yaml` and configure everything automatically. Click **Apply**.

---

## API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/students` | Get list of all students |
| `GET` | `/students/{id}` | Get a specific student by ID |
| `GET` | `/students/search?course={name}` | Search students by course (case-insensitive) |
| `POST` | `/students` | Add a new student |
| `PUT` | `/students/{id}` | Update student details |
| `DELETE` | `/students/{id}` | Delete a student |

### Sample JSON Request Body (POST / PUT)
```json
{
  "name": "Pamela Roy",
  "course": "Cybersecurity and AI",
  "age": 21
}
```

---

## H2 Web Database Console

1. Open `http://localhost:8080/h2-console` (or `https://<your-render-url>/h2-console`) in your browser.
2. Set **JDBC URL** to: `jdbc:h2:mem:studentdb`
3. Set **User Name** to: `sa` (password is empty).
4. Click **Connect** to query the `STUDENTS` table created by Hibernate.