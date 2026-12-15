code # Campus Placement Portal

A Spring Boot + MySQL campus placement management application.

## Features

- Form-based login with ADMIN and STUDENT roles
- Student records management (admin)
- Placement CRUD (admin)
- Student placement applications, with deadline and duplicate checks
- Admin application status updates (APPLIED, SHORTLISTED, SELECTED, REJECTED)
- Admin dashboard analytics and application status chart
- CSV exports for students, placements, applications, and status totals

## Requirements

- Java 21+
- MySQL 8+

## Database setup

Create the database once (do not drop an existing database):

```sql
CREATE DATABASE IF NOT EXISTS campus_placement;
```

The application uses the MySQL account `root` by default. Change the username in
`src/main/resources/application.properties` if your local setup uses another account.

## Run on macOS/Linux

From the project root:

```bash
export DB_PASSWORD='your-mysql-password'
chmod +x mvnw
./mvnw spring-boot:run
```

Open `http://localhost:8080/login.html`.

## Run tests

```bash
export DB_PASSWORD='your-mysql-password'
./mvnw test
```

## Main routes

- `GET /api/health`
- `GET /api/admin/dashboard` (ADMIN)
- `GET /api/admin/reports/students` (ADMIN CSV)
- `GET /api/admin/reports/placements` (ADMIN CSV)
- `GET /api/admin/reports/applications` (ADMIN CSV)
- `GET /api/admin/reports/application-status` (ADMIN CSV)
- `GET /api/placements` (STUDENT or ADMIN)
- `POST /api/applications?placementId={id}` (STUDENT; uses the logged-in student's linked `studentId`)
- `GET /api/applications/my` (STUDENT)
- `GET /api/applications` (ADMIN)
- `PATCH /api/applications/{id}/status?status=SELECTED` (ADMIN)

## Important account setup note

Each student login in `app_users` must have `role = 'STUDENT'` and `student_id`
set to that student's existing row ID in `students`. The admin login must have
`role = 'ADMIN'`. Passwords must be stored as BCrypt hashes, not plaintext.

The project uses `spring.jpa.hibernate.ddl-auto=update`; it updates the schema
without dropping existing tables. Back up your database before making schema changes.


## Technology Stack

- Java 21
- Spring Boot 4
- Spring Security
- Spring Data JPA
- Hibernate ORM
- MySQL 8+
- HTML5
- CSS3
- JavaScript
- Maven
- Git and GitHub

## Future Enhancements

- Email notifications for placement updates
- Resume upload functionality
- Advanced analytics and reports
- Docker containerization
- Cloud deployment

## Author

**Your Name**

B.Tech – Artificial Intelligence and Machine Learning