# Architecture Diagram

```mermaid
flowchart LR
    User[User] --> Frontend[React Frontend]
    Frontend --> QueryAI[AI Query Understanding]
    QueryAI --> SearchSvc[Product Search Service]
    SearchSvc --> Amazon[Amazon Adapter]
    SearchSvc --> Flipkart[Flipkart Adapter]
    SearchSvc --> Myntra[Myntra Adapter]
    SearchSvc --> Ajio[Ajio Adapter]
    Amazon --> Normalize[Product Normalization]
    Flipkart --> Normalize
    Myntra --> Normalize
    Ajio --> Normalize
    Normalize --> Match[Semantic Matching]
    Match --> Rank[Recommendation Scoring]
    Rank --> Explain[Recommendation Explanation]
    Explain --> Frontend
    Frontend --> ReviewAI[Review Summarization]
    Frontend --> Activity[Search History / Wishlist / Dashboard]
    Activity --> Postgres[(PostgreSQL)]
    SearchSvc --> Redis[(Redis Cache)]
    Rank --> Redis
    ReviewAI --> Redis
```

## Reading the diagram
- The frontend is only a client; it does not own business rules.
- AI query understanding turns a natural-language prompt into structured intent.
- Product search fans out through pluggable store adapters.
- Normalization and semantic matching make cross-store comparison possible.
- Ranking and explanation are separate so the scoring model can evolve independently.
- Activity and price history persist to PostgreSQL, while Redis handles hot data and cached AI responses.
