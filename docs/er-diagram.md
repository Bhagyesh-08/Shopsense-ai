# ER Diagram

```mermaid
erDiagram
    USERS ||--o{ SEARCH_HISTORY : has
    USERS ||--o{ WISHLIST_ITEMS : saves
    USERS ||--o{ RECOMMENDATIONS : receives
    PRODUCTS ||--o{ PRICE_HISTORY : tracks
    PRODUCTS ||--o{ REVIEWS : has
    STORES ||--o{ PRODUCTS : lists
    SEARCH_HISTORY ||--o{ RECOMMENDATIONS : drives
    RECOMMENDATIONS ||--o{ RECOMMENDATION_ITEMS : contains

    USERS {
        uuid id PK
        string full_name
        string email
        string password_hash
        string role
        boolean enabled
        instant created_at
        instant updated_at
    }

    STORES {
        uuid id PK
        string name
        string code
        boolean active
    }

    PRODUCTS {
        uuid id PK
        string store_id FK
        string title
        decimal current_price
        string category
        string url
        boolean available
    }

    REVIEWS {
        uuid id PK
        string product_id FK
        string summary
        decimal sentiment_score
        instant created_at
    }

    PRICE_HISTORY {
        uuid id PK
        string product_id FK
        string product_title
        string store
        decimal price
        instant recorded_at
    }

    SEARCH_HISTORY {
        uuid id PK
        uuid user_id FK
        string query_text
        string category
        decimal max_budget
        int result_count
        instant created_at
    }

    WISHLIST_ITEMS {
        uuid id PK
        uuid user_id FK
        string product_id
        string product_title
        string store
        instant created_at
    }

    RECOMMENDATIONS {
        uuid id PK
        uuid user_id FK
        string query_text
        decimal final_score
        instant created_at
    }

    RECOMMENDATION_ITEMS {
        uuid id PK
        uuid recommendation_id FK
        string canonical_key
        decimal score
        string explanation
    }
```

## Notes
- Some tables are planned for future persistence expansion and are documented now to show the intended domain model.
- Search history, wishlist, and price history are the first persisted operational tables in the current implementation.
- Product and review entities will likely be normalized into dedicated write models in a later microservice split.
