# Student Management System - Spring Boot & Hibernate

[![Deploy to Render](https://render.com/images/deploy-to-render-button.svg)](https://render.com/deploy?repo=https://github.com/Pamela1005/Java_Spring)

A modern, full-stack ready RESTful API and visual directory built with **Spring Boot 3**, **Hibernate ORM**, **Spring Data JPA**, **Role-Based Admin Access Control**, and **H2 In-Memory Database**.

## ✨ Features & Architecture

- **🔒 Role-Based Admin Access Control**: Read operations (`GET`) are publicly accessible to viewers and students. Data mutations (`POST`, `PUT`, `DELETE`) are strictly secured and require Admin authentication (`X-Admin-Token`).
- **👑 Pre-Configured Admin Account**:
  - **Username**: `admin`
  - **Password**: `admin123`
- **🎨 Modern Dark Web Dashboard**: Interactive UI at `/` with real-time statistics, search, filtering, and student portfolio cards.
- **⚡ Instant Real-Time Search**: Search students by name, course, or skills (e.g., *PyTorch*, *Quantum*, *Spring Boot*) in real time.
- **➕ Interactive Admin Modal**: Sign in as Admin directly from the UI to unlock student enrollment and record deletion.
- **📊 Academic Analytics**: Live statistics counters for total enrollment, average GPA, honors scholars, and security status.
- **🎓 Rich Academic Profiles**: Profiles include GPA, academic status (*Honor Roll, Research Fellow, Interning*), skills chips, email, and GitHub links.
- **🚀 Cloud-Ready for Render**: Preconfigured with `Dockerfile`, dynamic port binding (`server.port=${PORT:8080}`), and `render.yaml`.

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
    │   │   ├── AdminUser.java            # Hibernate @Entity for Admin credentials
    │   │   └── Student.java              # Hibernate @Entity (Rich Academic Profile)
    │   ├── repository/
    │   │   ├── AdminUserRepository.java  # Admin JPA Repository
    │   │   └── StudentRepository.java    # Spring Data JPA Repository (Derived & JPQL)
    │   ├── controller/
    │   │   ├── AuthController.java       # Admin Authentication & Token Sessions
    │   │   ├── HomeController.java       # Visual Dashboard UI & /health
    │   │   └── StudentController.java    # Protected REST API Endpoints & /stats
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

The server will start on port `8080`. Open **http://localhost:8080** to view the live dashboard!

---

## Deploy to Render (1-Click)

Click the **Deploy to Render** button above, or:
1. Open [dashboard.render.com/blueprints](https://dashboard.render.com/blueprints).
2. Click **New Blueprint Instance**.
3. Select `Pamela1005/Java_Spring`.
4. Click **Apply**.

---

## API Endpoints

### Public Endpoints
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/` | Visual interactive web dashboard |
| `GET` | `/students` | Get all students (supports optional `?search=` query) |
| `GET` | `/students/{id}` | Get specific student by ID |
| `GET` | `/students/search?query={q}` | Advanced search across name, course, and skills |
| `GET` | `/students/stats` | Real-time aggregate statistics (total, avg GPA, honors) |
| `GET` | `/health` | System health status JSON |

### Admin Protected Endpoints (Requires `X-Admin-Token` Header)
| Method | Endpoint | Header Required | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/login` | None | Sign in (`admin` / `admin123`) to receive token |
| `GET` | `/api/admin/system-info` | `X-Admin-Token` | Diagnostic telemetry (JVM memory, DB status) |
| `GET` | `/api/admin/endpoints` | `X-Admin-Token` | Complete endpoints catalog with security levels |
| `POST` | `/students` | `X-Admin-Token` | Enroll a new student |
| `PUT` | `/students/{id}` | `X-Admin-Token` | Update an existing student |
| `DELETE` | `/students/{id}` | `X-Admin-Token` | Delete a student |
| `POST` | `/api/auth/logout` | `X-Admin-Token` | Terminate and invalidate active admin session |

### Admin Login Example (cURL)
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "admin123"}'
```
Response:
```json
{
  "success": true,
  "token": "ADM-xxxx-xxxx-xxxx",
  "username": "admin",
  "role": "ADMIN"
}
```

---

## H2 Web Database Console

1. Open `http://localhost:8080/h2-console` (or `https://<your-render-url>/h2-console`).
2. Set **JDBC URL** to: `jdbc:h2:mem:studentdb`
3. Set **User Name** to: `sa` (password is empty).
4. Click **Connect** to run SQL queries on the `STUDENTS` and `ADMIN_USERS` tables created by Hibernate.