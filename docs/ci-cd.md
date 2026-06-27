# CI/CD Guide

## Pipeline
The GitHub Actions workflow in `.github/workflows/ci.yml` validates the project on every push and pull request.

## Checks
- Backend tests with Maven
- Frontend tests with Vitest
- Frontend production build with Vite
- Docker image builds for backend and frontend
- Docker Compose configuration validation

## Why this matters
- It catches regressions before merge.
- It ensures the React app and Spring Boot backend stay in sync.
- It exercises the packaging path that will be used for deployment.

## Future upgrades
- Push images to a registry
- Add deployment jobs for staging and production
- Add separate database migration verification
