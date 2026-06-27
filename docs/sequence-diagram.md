# Sequence Diagram

```mermaid
sequenceDiagram
    actor User
    participant Frontend
    participant AI as AI Query Service
    participant Search as Product Search Service
    participant Match as Semantic Matching
    participant Rank as Recommendation Engine
    participant Explain as Explanation Service
    participant API as Backend API

    User->>Frontend: Type natural-language shopping query
    Frontend->>AI: POST /api/v1/ai/query/understand
    AI-->>Frontend: Structured intent (category, budget, colors, usage)
    Frontend->>API: GET /api/v1/products/search
    API->>Search: Search with intent filters
    Search->>Search: Fetch adapter results
    Search->>Match: Group near-duplicates
    Match-->>Search: Canonical product groups
    Search-->>Frontend: Grouped products
    Frontend->>API: POST /api/v1/recommendations/rank
    API->>Rank: Weighted scoring over grouped products
    Rank->>Explain: Build human-readable rationale
    Explain-->>Rank: Recommendation explanation
    Rank-->>Frontend: Ranked recommendation set
    Frontend->>API: POST /api/v1/reviews/summarize
    API-->>Frontend: Pros, cons, complaints, sentiment
```

## Why this flow matters
- The user never has to manually filter before the system understands intent.
- Search, matching, and ranking are isolated so they can scale and evolve separately.
- Explanations and review summaries are returned explicitly to support trust and interview discussion.
