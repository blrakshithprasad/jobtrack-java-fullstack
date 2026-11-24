# JobTrack — Java Full Stack Job Application Tracker

A full-stack portfolio project for managing a job search pipeline. Users can register, sign in, create and update job applications, track application stages, record follow-up dates, search/filter applications, and view dashboard metrics.

## Technology stack

- **Backend:** Java 17, Spring Boot 3.4, Spring Web, Spring Data JPA, Spring Security, Bean Validation
- **Authentication:** JWT (JJWT) and BCrypt password hashing
- **Database:** MySQL 8.4
- **Frontend:** React 18, Vite, responsive CSS, Lucide icons
- **Deployment/local orchestration:** Docker and Docker Compose

## Features

- User registration and login with signed JWT tokens
- Password hashing using BCrypt
- User-scoped application data (a user can only access their own records)
- Create, read, update and delete job applications
- Application statuses: Saved, Applied, Assessment, Interview, Offer, Rejected and Withdrawn
- Search by company, role or location and filter by status
- Dashboard totals for applications, active pipeline, interviews/assessments and offers
- Follow-up dates, notes, job posting links and applied dates
- Request validation and consistent API error messages
- Health endpoint at `/actuator/health`

## Run with Docker (recommended)

1. Install Docker Desktop.
2. Copy `.env.example` to `.env` and replace the example secrets.
3. From the project root run:

   ```bash
   docker compose up --build
   ```

4. Open the frontend at <http://localhost:5173>.
5. Backend API: <http://localhost:8080>; health: <http://localhost:8080/actuator/health>.

The MySQL container is exposed on host port `3307` to avoid conflicts with a local MySQL server.

## Run without Docker

### 1. Database

Create a MySQL database named `jobtrack` and a user with access to it. Configure environment variables or edit local values in `backend/src/main/resources/application.yml`.

### 2. Backend

Requirements: JDK 17+ and Maven 3.9+.

```bash
cd backend
export DB_URL='jdbc:mysql://localhost:3306/jobtrack?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
export DB_USERNAME='jobtrack'
export DB_PASSWORD='your-password'
export JWT_SECRET='replace-with-a-random-secret-at-least-32-characters-long'
mvn spring-boot:run
```

### 3. Frontend

Requirements: Node.js 20+.

```bash
cd frontend
npm install
npm run dev
```

Open <http://localhost:5173>. Set `VITE_API_URL` if the API is hosted somewhere other than `http://localhost:8080/api`.

## REST API

All authenticated routes require `Authorization: Bearer <token>`.

| Method | Endpoint | Purpose | Auth |
|---|---|---|---|
| POST | `/api/auth/register` | Create account | No |
| POST | `/api/auth/login` | Sign in | No |
| GET | `/api/applications` | List current user's applications | Yes |
| POST | `/api/applications` | Create an application | Yes |
| PUT | `/api/applications/{id}` | Update an application | Yes |
| DELETE | `/api/applications/{id}` | Delete an application | Yes |
| GET | `/api/dashboard` | Get dashboard counts | Yes |
| GET | `/actuator/health` | Health check | No |

### Example create request

```json
{
  "company": "Example Technologies",
  "role": "Java Developer Intern",
  "location": "Bengaluru",
  "jobUrl": "https://example.com/careers/role",
  "status": "APPLIED",
  "appliedDate": "2026-11-18",
  "followUpDate": "2026-11-25",
  "notes": "Applied through the company careers page"
}
```

## Deployment guide

A practical deployment split is:

1. **MySQL:** provision a managed MySQL database (for example, Railway MySQL) and note its JDBC connection details.
2. **Backend:** deploy the `backend` directory as a Docker service. Set `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET` (32+ characters), `FRONTEND_URL` (the deployed frontend origin), and `PORT` if your host requires it.
3. **Frontend:** deploy the `frontend` directory as a Docker service. Set build argument `VITE_API_URL` to `https://YOUR-BACKEND-DOMAIN/api`.
4. Once the frontend has a public URL, update backend `FRONTEND_URL` to that exact origin and redeploy the backend.
5. Verify `/actuator/health`, register a test account, create an application, refresh the page, and confirm the record persists.

For static hosting instead of the frontend Dockerfile, run `npm run build` in `frontend` and publish the generated `dist` directory. Configure `VITE_API_URL` at build time.

**Production hardening before public use:** use a managed database with TLS and backups, strong unique secrets, HTTPS, restrictive CORS, database migrations (Flyway), rate limiting on authentication, and a proper secret manager. The current JPA schema setting is `update` for a straightforward portfolio setup; use versioned migrations for a production team environment.

## GitHub publishing

Create an empty GitHub repository named `jobtrack-java-fullstack`, then run from this folder:

```bash
git init
git add .
git commit -m "Build JobTrack Java full-stack application"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/jobtrack-java-fullstack.git
git push -u origin main
```

Do not commit `.env`, database passwords, JWT secrets, or real user data.

## Resume description (use after you have run and verified it)

**JobTrack — Job Application Management Platform**  
Built a full-stack job application tracker using Java, Spring Boot, React and MySQL. Implemented JWT-based authentication, user-scoped REST APIs, CRUD workflows, application-stage tracking, search/filter functionality and dashboard analytics. Containerized the application with Docker Compose for reproducible local setup and deployment.

Only add quantified results after measuring them (for example, API test coverage, response time, or number of test cases passed).
