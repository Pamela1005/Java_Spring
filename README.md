# Student Management System - Spring Boot & Hibernate

[![Deploy to Render](https://render.com/images/deploy-to-render-button.svg)](https://render.com/deploy?repo=https://github.com/Pamela1005/Java_Spring)

A modern, full-stack ready RESTful API and visual directory built with **Spring Boot 3**, **Hibernate ORM**, **Spring Data JPA**, and **H2 In-Memory Database**.

## ✨ What's New & Appealing

- **🎨 Modern Dark Web Dashboard**: Visit the root URL (`/`) for a sleek, glassmorphic UI with real-time statistics, search, filtering, and student portfolio cards.
- **⚡ Instant Real-Time Search**: Search through students by name, course, or skills (e.g., *PyTorch*, *Quantum*, *Spring Boot*) in real time.
- **➕ Interactive Student Enrollment**: Add and delete students directly from the web interface via live REST API calls.
- **📊 Academic Analytics**: Live statistics counters for total enrollment, average GPA, honors scholars, and database engine health.
- **🎓 Rich Academic Profiles**: Each student record now includes GPA, status (*Honor Roll, Research Fellow, Interning*), skills list, email, and GitHub links.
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
    │   │   └── Student.java              # Hibernate @Entity (Rich Academic Profile)
    │   ├── repository/
    │   │   └── StudentRepository.java    # Spring Data JPA Repository (Derived & JPQL Queries)
    │   ├── controller/
    │   │   ├── HomeController.java       # Visual Dashboard UI & /health
    │   │   └── StudentController.java    # Full REST API Endpoints & /stats
    │   └── StudentApplication.java       # Main entry point & 10 diverse seed profiles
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

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/` | Visual interactive web dashboard |
| `GET` | `/students` | Get all students (supports optional `?search=` query) |
| `GET` | `/students/{id}` | Get specific student by ID |
| `GET` | `/students/search?query={q}` | Advanced search across name, course, and skills |
| `GET` | `/students/stats` | Real-time aggregate statistics (total, avg GPA, honors) |
| `POST` | `/students` | Enroll a new student |
| `PUT` | `/students/{id}` | Update existing student |
| `DELETE` | `/students/{id}` | Delete a student |
| `GET` | `/health` | System health status JSON |

### Sample JSON Request Body (POST / PUT)
```json
{
  "name": "Samantha Wu",
  "course": "Artificial Intelligence",
  "age": 22,
  "gpa": 3.95,
  "skills": "PyTorch, Computer Vision, Python, Java",
  "status": "Honor Roll",
  "github": "https://github.com/samanthawu"
}
```

---

## H2 Web Database Console

1. Open `http://localhost:8080/h2-console` (or `https://<your-render-url>/h2-console`).
2. Set **JDBC URL** to: `jdbc:h2:mem:studentdb`
3. Set **User Name** to: `sa` (password is empty).
4. Click **Connect** to run SQL queries on the `STUDENTS` table created by Hibernate.