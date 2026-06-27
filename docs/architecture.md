# Architecture Overview

## Goal
AI Commerce Assistant is an intelligent commerce recommendation platform, not a storefront. The system is designed to understand user intent, search across multiple product sources, normalize inconsistent catalog data, and rank results based on relevance and usefulness.

## Core architectural choice
We are starting with a modular monolith in a single repository.

### Why this is the right starting point
- It keeps the system easy to develop and test early on.
- It preserves strong boundaries so modules can later be extracted into microservices.
- It avoids premature distributed-system complexity before the product behavior is proven.

## Initial boundaries
- `backend/` contains the Spring Boot application and all backend modules.
- `frontend/` will contain the React application in a later step.
- `docs/` stores architecture, diagrams, and implementation notes.
- `infra/` will later hold Docker and deployment assets.

## Planned backend modules
- Authentication and identity
- Product ingestion adapters
- Product normalization
- AI query understanding
- Semantic matching
- Ranking and recommendations
- Review summarization
- Price tracking and alerts
- Caching and search history

## Data strategy
We will not rely on live scraping as the core mechanism.

During development, product data will come from:
- Mock catalogs
- Public datasets
- Sample JSON files
- Public APIs where available

The ingestion layer will be adapter-based so future integrations with commerce partners can be added without changing the rest of the application.

## Product ingestion module
- Vendor-specific adapters return their own raw product records
- A normalization service converts all vendor records into a shared product DTO
- A search service orchestrates adapter execution and simple filtering
- Mock catalogs are used during development so the system remains testable without external dependencies

## AI query understanding module
- A dedicated service interprets natural-language shopping requests into structured search intent
- Development uses a deterministic rule-based interpreter so behavior is testable and explainable
- The output includes category, budget, brand, color, usage hints, keywords, and confidence
- The service boundary can later be swapped to an LLM provider without affecting the controller or search layers

## Recommendation scoring module
- A dedicated ranking service scores grouped products with configurable weights
- The score combines rating, review volume, price value, discount, delivery speed, and popularity proxy
- Each recommendation returns a score breakdown and a human-readable explanation
- The ranking layer is separated from search so future personalization can be added without rewriting discovery logic

## Review summarization module
- A dedicated service converts raw review text into pros, cons, common complaints, and overall opinion
- Development uses heuristic keyword-based summarization so the output is predictable and easy to test
- Review summaries are exposed through a dedicated API for future AI-provider replacement
- Recommendation explanations are separated into their own service so they can evolve independently from scoring

## Price tracking module
- A dedicated history table stores recorded prices for each product over time
- Trend analytics expose current, lowest, highest, and average prices
- The service calculates price change amount and percentage for historical analysis
- The module prepares the system for future drop-alert and forecasting features

## User activity module
- Authenticated search history records capture intent, category, budget, and result count
- Wishlist items are stored per user with duplicate protection
- The dashboard aggregates recent searches, wishlist counts, and actionable insights
- User activity endpoints stay close to the authenticated principal instead of inventing a separate session layer

## Frontend module
- A Vite + React + TypeScript app provides the dashboard experience
- Tailwind keeps the visual system consistent and deliberate
- Typed service clients consume the backend modules directly
- The UI is organized around search, ranking, review, price, and activity flows

## Docker module
- Multi-stage images package backend and frontend for deployment
- Compose runs PostgreSQL and Redis alongside the application containers
- Environment-driven configuration keeps the stack portable across local and production-like environments
- The frontend is served by Nginx so routing remains stable for single-page navigation

## API strategy
- Versioned REST APIs under `/api/v1`
- Swagger/OpenAPI documentation for every public endpoint
- DTOs between controller and domain layers to avoid leaking persistence or vendor models

## Backend design principles
- Controllers stay thin
- Business rules live in services
- External systems are hidden behind adapters
- Domain objects are independent from persistence objects
- Errors are translated consistently through global exception handling

## What comes next
The next module will introduce authentication foundations, user identity, and security structure.
