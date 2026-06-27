# AI Commerce Assistant

AI Commerce Assistant is a production-oriented intelligent commerce recommendation platform. It is designed to understand natural language shopping intent, normalize product data from multiple commerce sources, rank options with configurable scoring, and explain recommendations clearly.

## Step 1: Foundation

This first step establishes the backend bootstrap and repository structure so the rest of the system can be built as a clean, modular platform.

### What is included now
- A Spring Boot 21 backend scaffold
- A versioned health endpoint at `/api/v1/health`
- Repository guardrails with a `.gitignore`

## Step 2: Authentication Foundation

This module adds the first production security boundary:
- User registration and login endpoints
- JWT token generation and validation
- A custom `UserDetailsService` backed by JPA
- Stateless Spring Security configuration
- A protected profile endpoint at `/api/v1/auth/me`

## Step 3: Product Ingestion and Normalization

This module introduces the adapter-based product search foundation:
- Vendor-specific mock adapters for Amazon, Flipkart, Myntra, and Ajio
- A shared normalized `ProductResponse`
- A product search endpoint at `/api/v1/products/search`
- A pluggable ingestion layer that can later point to official APIs or partner feeds

## Step 4: AI Query Understanding

This module converts natural-language shopping text into structured search intent:
- Category detection
- Budget extraction
- Brand and color detection
- Usage intent detection
- Confidence scoring and explanation generation

## Step 5: Semantic Product Matching

This module groups near-duplicate products across stores into canonical clusters:
- Token-based similarity over title, category, description, features, and specifications
- Heuristic grouping for similar listings across vendors
- Canonical product selection with a visible similarity score

## Step 6: Recommendation Scoring and Ranking

This module ranks grouped products with a configurable weighted score:
- Rating
- Review count
- Price value
- Discount
- Delivery speed
- Popularity proxy
- Short explanation for each recommendation

## Step 7: Review Summarization and Recommendation Explanations

This module turns raw review text into concise product intelligence:
- Pros and cons extraction
- Common complaint clustering
- Overall opinion and sentiment score
- Recommendation explanation service separated from ranking logic

## Step 8: Price Tracking and Historical Analytics

This module stores historical prices and exposes trend analytics:
- Price capture events over time
- Current, lowest, highest, and average price
- Price change amount and percentage
- Time-series history for future drop alerts

## Step 9: Search History, Wishlist, and Dashboard Foundations

This module captures user intent and saved items:
- Authenticated search history persistence
- Wishlist item management
- User dashboard aggregation
- Insight generation from saved activity

## Step 10: Frontend Setup and Initial Dashboard Screens

This module introduces the React frontend foundation:
- Vite + TypeScript + Tailwind application shell
- Dashboard, search, wishlist, history, and price screens
- Typed API service layer aligned to backend contracts
- Reusable UI components for product cards and stats

## Step 11: Docker and Compose Orchestration

This module packages the stack for local deployment:
- Multi-stage Docker builds for backend and frontend
- PostgreSQL and Redis containers orchestrated through Compose
- Nginx serving the React app in production mode
- Environment variable-based configuration for portable deployment

## Step 12: Testing and CI/CD

This module adds quality gates and automation:
- JUnit and Mockito backend tests
- Vitest frontend component tests
- GitHub Actions pipeline for backend, frontend, and Docker validation
- CI/CD documentation in `docs/ci-cd.md`

## Documentation Update
- Deployment guide in `docs/deployment.md`
- Architecture overview in `docs/architecture.md`
- Project roadmap in this `README.md`
- CI/CD guide in `docs/ci-cd.md`
- Architecture diagram in `docs/architecture-diagram.md`
- ER diagram in `docs/er-diagram.md`
- Sequence diagram in `docs/sequence-diagram.md`
- API reference in `docs/api.md`
- Future improvements in `docs/future-improvements.md`
- Demo guide in `docs/demo.md`

## Demo Credentials
- Email: `demo@aicommerce.ai`
- Password: `DemoPass123!`

## Production Readiness Review
### Strong points
- Clean Architecture boundaries are explicit across backend, frontend, and deployment layers.
- The ingestion layer is adapter-based, so future commerce partners can be added without rewriting search.
- AI query understanding, recommendation scoring, review summarization, and explanation generation are isolated services.
- The frontend, Docker, and CI/CD layers are already scaffolded with typed contracts and quality gates.

### Residual risks
- Product data is still mock-based during development, so live partner integration remains future work.
- The current semantic matching and review summarization layers are heuristic and should be replaced with embeddings or AI-backed services in production.
- Docker validation could not be run in this terminal because Docker is not installed here.

### Recommended next hardening steps
- Add database migrations with Flyway or Liquibase.
- Replace heuristic search and review logic with richer model-backed implementations.
- Add rate limiting, audit logging, and refresh-token rotation before public launch.

### Why this is the first step
- It gives us a stable execution base before adding authentication, search, ranking, caching, or AI workflows.
- It keeps the backend deployable from day one.
- It creates the seam where later modules can plug in without rewriting the foundation.

## Planned modules
1. Backend foundation and observability
2. Authentication and user profiles
3. Product ingestion adapters and normalization
4. AI query understanding
5. Semantic matching and ranking
6. Recommendations, reviews, and price tracking
7. React frontend and dashboard
8. Docker, testing, and CI/CD

## Architecture direction
- Clean Architecture with clear boundaries
- Modular monolith first, with future microservice extraction in mind
- Pluggable product ingestion instead of live scraping
- Redis for caching and PostgreSQL for persistence
- AI services isolated behind dedicated interfaces

## Repo layout target
- `backend/` - Spring Boot application and domain modules
- `frontend/` - React application
- `docs/` - architecture, ER, sequence, and deployment documentation
- `infra/` - Docker and deployment assets later in the build

## Next step
The project is now scaffolded end-to-end. Next would be implementation hardening or replacing the demo-only heuristics with production integrations.
