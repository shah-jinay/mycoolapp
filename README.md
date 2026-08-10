# Job Application Tracker

A full-stack app for tracking job applications — the company you applied to, the role, its current status, and the full history of status changes over time.

Built as a learning project pairing a Spring Boot REST API with a React frontend.

## Features

- Add job applications and link them to a company
- List applications with pagination and sorting
- Filter applications by status
- Update an application (company, position, status)
- Update just the status, with every change recorded to a history log
- View the full status-change history for an application
- Delete an application
- Manage companies (create/list/view)

Status values: `APPLIED`, `INTERVIEW`, `OFFER`, `REJECTED`, `WITHDRAWN`.

## Tech Stack

**Backend**
- Java 21
- Spring Boot 4.1 (Web MVC, Spring Data JPA, Validation)
- PostgreSQL (runtime) / H2 (tests)
- Flyway — versioned database migrations
- Maven

**Frontend**
- React 19
- Vite
- ESLint

**Infra / Tooling**
- Docker (multi-stage build — frontend and backend compiled into a single runtime image)
- Docker Compose (local PostgreSQL)
- GitHub Actions — CI (backend tests + frontend build) and CD (publishes a Docker image to GHCR on `main`)

## Project Structure

```
mycoolapp/
├── src/main/java/.../mycoolapp
│   ├── application/        # Services + mappers (business logic)
│   ├── config/              # App-level config & typed properties
│   ├── repository/          # Spring Data JPA repositories
│   └── rest/
│       ├── company/         # Company controller, entity, DTOs
│       ├── job/              # Job controller, entity, DTOs
│       └── exception/        # Global exception handling
├── src/main/resources/
│   ├── db/migration/         # Flyway SQL migrations
│   └── application*.properties
├── frontend/                 # React + Vite single-page app
├── compose.yaml              # Local PostgreSQL for development
├── Dockerfile                # Multi-stage build (frontend → backend → runtime)
└── .github/workflows/        # CI/CD pipeline
```

The backend follows a simple layered architecture: **controller → service → repository**, with dedicated request/response DTOs and mappers so JPA entities never leak out through the API.

## API Overview

| Method | Endpoint                | Description                          |
|--------|--------------------------|---------------------------------------|
| GET    | `/jobs`                  | List jobs (paginated, sortable, filterable by `status`) |
| GET    | `/jobs/{id}`              | Get a single job                     |
| GET    | `/jobs/{id}/history`       | Get status-change history for a job  |
| POST   | `/jobs`                  | Create a job application             |
| PUT    | `/jobs/{id}`               | Update a job application             |
| PATCH  | `/jobs/{id}/status`        | Update just the status (recorded to history) |
| DELETE | `/jobs/{id}`               | Delete a job application             |
| GET    | `/companies`              | List companies                       |
| GET    | `/companies/{id}`          | Get a single company                 |
| POST   | `/companies`              | Create a company                     |

`GET /jobs` query params: `status`, `page` (default `0`), `size` (default `5`), `sortBy` (default `id`), `direction` (default `asc`).

## Getting Started

### Prerequisites
- Java 21
- Node.js 22
- Docker (for local PostgreSQL)

### 1. Start the database
```bash
docker compose up -d
```

### 2. Run the backend
```bash
./mvnw spring-boot:run
```
The API starts on `http://localhost:8080` using the `dev` profile (see `application-dev.properties`), which runs Flyway migrations automatically against the local PostgreSQL instance.

### 3. Run the frontend
```bash
cd frontend
npm install
npm run dev
```
The dev server starts on `http://localhost:5173` and proxies API calls to the backend.

### Running tests
```bash
./mvnw test
```
Tests run against an in-memory H2 database (`application-test.properties`), so no Docker container is required.

## Configuration

| Property                     | Env var         | Default (dev)                                      |
|-------------------------------|-----------------|------------------------------------------------------|
| `spring.datasource.url`       | `DB_URL`        | `jdbc:postgresql://localhost:5433/jobtracker`         |
| `spring.datasource.username`  | `DB_USERNAME`   | `jobtracker`                                          |
| `spring.datasource.password`  | `DB_PASSWORD`   | `jobtracker`                                          |
| `app.frontend-url`            | `FRONTEND_URL`  | `http://localhost:5173`                               |
| `app.jobs.default-page-size`  | —                | `5`                                                    |
| `app.jobs.max-page-size`      | —                | `50`                                                   |

## Docker

Build and run the whole app (frontend baked into the backend's static resources) as a single image:
```bash
docker build -t mycoolapp .
docker run -p 8080:8080 --env-file .env mycoolapp
```

## CI/CD

On every push/PR to `main`, GitHub Actions runs backend tests and a frontend build. On push to `main`, it additionally builds and publishes a Docker image to the GitHub Container Registry (`ghcr.io`).