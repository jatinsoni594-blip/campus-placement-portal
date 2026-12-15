# 🎓 Campus Placement Portal

A full-stack **Campus Placement Management System** built using Java, Spring Boot, Spring Security, MySQL, HTML, CSS and JavaScript.

The application provides a centralized platform where students can explore placement opportunities and apply for jobs, while administrators can manage students, placements, applications and placement analytics.

---

## 📌 Table of Contents

- [Project Overview](#-project-overview)
- [Features](#-features)
- [Technology Stack](#-technology-stack)
- [Project Architecture](#-project-architecture)
- [Application Modules](#-application-modules)
- [Database Setup](#-database-setup)
- [Installation and Setup](#-installation-and-setup)
- [API Endpoints](#-api-endpoints)
- [Security](#-security)
- [Screenshots](#-screenshots)
- [Future Enhancements](#-future-enhancements)
- [Author](#-author)

---

## 🚀 Project Overview

The Campus Placement Portal is designed to simplify and digitize the college placement process.

It provides two types of users:

**1. Admin**
- Manage student records.
- Add, update and delete placement opportunities.
- View student applications.
- Update application statuses.
- Monitor placement statistics.
- Download CSV reports.

**2. Student**
- Login securely.
- Explore available placement opportunities.
- Apply for eligible placements.
- Track application status.
- View application history.

---

## ✨ Features

### Admin Features
- Admin authentication and authorization.
- Student records management.
- Placement CRUD operations.
- Application management.
- Update application status.
- Dashboard statistics.
- Placement success rate analytics.
- Application status chart.
- CSV report downloads.

### Student Features
- Student login.
- View available placements.
- Apply for placement opportunities.
- Application deadline validation.
- Duplicate application prevention.
- View personal applications.
- Track application status.

### Application Status

| Status | Description |
|---|---|
| APPLIED | Application submitted |
| SHORTLISTED | Student shortlisted |
| SELECTED | Student selected |
| REJECTED | Application rejected |

---

## 🛠 Technology Stack

| Technology | Purpose |
|---|---|
| Java 21+ | Backend programming |
| Spring Boot 4 | Backend framework |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database operations |
| Hibernate ORM | Object-relational mapping |
| MySQL 8+ | Relational database |
| HTML5 | Frontend structure |
| CSS3 | Frontend styling |
| JavaScript | Frontend functionality |
| Maven | Dependency management |
| Git & GitHub | Version control |

---

## 🏗 Project Architecture

The application follows a client-server architecture.

```text
          STUDENT / ADMIN
                 |
                 v
       HTML + CSS + JavaScript
                 |
                 v
          Spring Boot Server
                 |
        +--------+--------+
        |                 |
        v                 v
 Spring Security      REST APIs
        |                 |
        +--------+--------+
                 |
                 v
          Spring Data JPA
                 |
                 v
              MySQL
```

---

## 📂 Application Modules

### 1. Authentication Module
- Login using email and password.
- Role-based access control.
- Separate Admin and Student dashboards.
- BCrypt password hashing.

### 2. Student Management Module
- Manage student records.
- Connect student accounts with student records.

### 3. Placement Management Module
- Create placement opportunities.
- View placements.
- Update placement details.
- Delete placements.

### 4. Application Management Module
- Students can apply for placements.
- Prevent duplicate applications.
- Validate application deadlines.
- Admin can update application statuses.

### 5. Admin Dashboard
- Total students.
- Total placements.
- Total applications.
- Active placements.
- Selected and rejected applications.
- Placement success rate.
- Application status analytics.

### 6. Reporting Module
- Download Students CSV.
- Download Placements CSV.
- Download Applications CSV.
- Download Application Status CSV.

---

## 🗄 Database Setup

The project uses MySQL as its relational database.

Create the database:

```sql
CREATE DATABASE IF NOT EXISTS campus_placement;
```

Select the database:

```sql
USE campus_placement;
```

The application uses the MySQL account `root` by default.

Update the database username in:

`src/main/resources/application.properties`

Example configuration:

```properties
spring.application.name=campus-placement-portal

spring.datasource.url=jdbc:mysql://localhost:3306/campus_placement
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

**Important:** The application uses `spring.jpa.hibernate.ddl-auto=update` to update the database schema without dropping existing tables. Always back up your database before schema changes.

---

## ⚙ Installation and Setup

### Prerequisites

Install the following:

- Java 21 or above
- MySQL 8 or above
- Git
- Maven (optional if using Maven Wrapper)

### Step 1: Clone Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate to the project directory:

```bash
cd campus-placement-portal
```

### Step 2: Create Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE IF NOT EXISTS campus_placement;
```

### Step 3: Configure Database Password

On macOS/Linux:

```bash
export DB_PASSWORD='your-mysql-password'
```

### Step 4: Run Application

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

### Step 5: Open Application

Open your browser:

```text
http://localhost:8080/login.html
```

The application should now be running.

### Step 6: Run Tests

```bash
./mvnw test
```

---

## 🔗 API Endpoints

### General APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/health` | Health check |
| GET | `/api/placements` | View placements |

### Admin APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/admin/dashboard` | Dashboard statistics |
| GET | `/api/applications` | View all applications |
| GET | `/api/admin/reports/students` | Download students CSV |
| GET | `/api/admin/reports/placements` | Download placements CSV |
| GET | `/api/admin/reports/applications` | Download applications CSV |
| GET | `/api/admin/reports/application-status` | Download status CSV |

### Student APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/placements` | View placements |
| POST | `/api/applications?placementId={id}` | Apply for placement |
| GET | `/api/applications/my` | View own applications |

### Application Status API

| Method | Endpoint | Description |
|---|---|---|
| PATCH | `/api/applications/{id}/status?status=SELECTED` | Update application status |

**Note:** Admin-only and Student-only endpoints require the appropriate authenticated role.

---

## 🔐 Security

The application uses Spring Security for authentication and authorization.

- Role-based access control using ADMIN and STUDENT roles.
- BCrypt password hashing.
- Protected Admin APIs.
- Students can view their own applications.
- Admins can manage placements and applications.

### Important Account Setup

Each student login in `app_users` must have:

- `role = 'STUDENT'`
- `student_id` linked to the student's existing ID in the `students` table.

The Admin login must have:

- `role = 'ADMIN'`

Passwords must be stored as BCrypt hashes, not plaintext.

---

## 📸 Screenshots

Add your actual application screenshots in a folder named `screenshots`.

Suggested screenshots:

1. Login Page
2. Admin Dashboard
3. Placement Analytics
4. Placement Management
5. Application Management
6. Student Dashboard
7. Student Application History

Example Markdown:

```markdown
![Admin Dashboard](screenshots/admin-dashboard.png)

![Student Dashboard](screenshots/student-dashboard.png)
```

---

## 🔮 Future Enhancements

- Email notifications for placement updates.
- Resume upload functionality.
- Advanced analytics and reports.
- Docker containerization.
- Cloud deployment.

---

## 👨‍💻 Author

**Your Name**

B.Tech – Artificial Intelligence and Machine Learning

---

## ⭐ Support

If you find this project useful, consider giving the repository a star on GitHub.

**Built with Java, Spring Boot and MySQL.**
