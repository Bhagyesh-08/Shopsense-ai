# Deployment Guide

## Local Run

This repository is configured to run with Docker Compose.

### Services
- PostgreSQL on `5432`
- Redis on `6379`
- Backend API on `8080`
- Frontend web app on `3000`

### Start
```bash
docker compose up --build
```

### Environment
Copy `.env.example` to `.env` and adjust values if needed.

### Notes
- The backend uses environment-driven configuration for database and JWT settings.
- The frontend image is built from the React app and served via Nginx.
- In a real production deployment, Flyway or Liquibase would replace ad hoc schema updates.
