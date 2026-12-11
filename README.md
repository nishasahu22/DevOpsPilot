# DevOpsPilot

A local-first CI/CD Pipeline Monitoring Platform built with Java 17, Spring Boot, React, and H2.

> **Honest scope:** This starter includes a working project registry, simulated pipeline runs, build history, deployment records, dashboard metrics, REST API, automated backend tests, Docker support, and GitHub Actions CI. Pipeline execution is simulated inside the application; it does not execute arbitrary shell commands or deploy to a real cloud.

## Requirements

- Java 17+
- Maven 3.9+
- Node.js 20+
- npm
- Docker Desktop (optional)

## 1. Run the backend

```bash
cd backend
mvn spring-boot:run
```

Backend: http://localhost:8080  
Health: http://localhost:8080/api/health  
H2 console: http://localhost:8080/h2-console

H2 console settings:
- JDBC URL: `jdbc:h2:mem:devopspilot`
- User: `sa`
- Password: (leave blank)

The database is in-memory and resets when the backend stops. For a persistent database, configure MySQL in `backend/src/main/resources/application.properties` (instructions are included there).

## 2. Run the frontend

In a second terminal:

```bash
cd frontend
npm install
npm run dev
```

Open http://localhost:5173

The Vite dev server proxies `/api` requests to `http://localhost:8080`.

## 3. Test

Backend tests:

```bash
cd backend
mvn test
```

Frontend production build:

```bash
cd frontend
npm run build
```

## Main features

- Create, list, and delete projects
- Trigger a simulated CI pipeline
- View pipeline runs and their stage results
- Record deployments for a project
- Dashboard metrics and recent activity
- REST API health endpoint
- GitHub Actions workflow for backend tests and frontend build
- Docker Compose for local container startup

## API quick reference

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/health` | Health status |
| GET | `/api/dashboard` | Dashboard metrics |
| GET | `/api/projects` | List projects |
| POST | `/api/projects` | Create project |
| DELETE | `/api/projects/{id}` | Delete project |
| GET | `/api/pipelines` | List pipeline runs |
| POST | `/api/pipelines/trigger/{projectId}` | Trigger simulated pipeline |
| GET | `/api/deployments` | List deployments |
| POST | `/api/deployments` | Record deployment |

Example create project:

```json
{
  "name": "Payment Service",
  "repositoryUrl": "https://github.com/example/payment-service",
  "description": "Demo Spring Boot service",
  "environment": "DEVELOPMENT"
}
```

## Docker

From the repository root:

```bash
docker compose up --build
```

Frontend: http://localhost:5173  
Backend: http://localhost:8080

## Upload to GitHub

Create an empty public repository named `DevOpsPilot`, then from this folder:

```bash
git init
git add .
git commit -m "Initial DevOpsPilot release"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/DevOpsPilot.git
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.

## Security and production notes

This is a portfolio/demo starter, not a production deployment platform. It intentionally does not accept or run arbitrary build scripts, store cloud credentials, or perform real deployments. Before production use, add authentication/authorization, persistent database migrations, secret management, audit logging, rate limiting, and a real isolated CI runner integration.
