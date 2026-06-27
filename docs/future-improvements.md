# Future Improvements

## Platform Evolution
- Split the modular monolith into services when product boundaries harden.
- Move from heuristic parsing to an LLM-backed query understanding service.
- Replace heuristic semantic matching with embeddings and vector search.
- Add Kafka for async price alerts and recommendation refresh jobs.
- Add Elasticsearch for full-text and faceted discovery.

## Infrastructure
- Add Flyway or Liquibase migrations.
- Push Docker images to a registry.
- Add Kubernetes manifests or Helm charts.
- Add AWS deployment with managed PostgreSQL and Redis.

## Product Features
- Price drop alerts.
- Saved comparison lists.
- Personalized recommendations based on search history.
- Notification service for email or push updates.
- Review spam and anomaly detection.

## Security and Compliance
- Support Google OAuth.
- Add refresh token rotation and device management.
- Add audit logging for sensitive actions.
- Introduce rate limiting and abuse protection.
