# API Documentation

## Base Path
All backend APIs are versioned under `/api/v1`.

## Health
- `GET /api/v1/health`
- Returns backend status.

## Authentication
- `POST /api/v1/auth/register`
- `POST /api/v1/auth/login`
- `GET /api/v1/auth/me`

## AI Query Understanding
- `POST /api/v1/ai/query/understand`
- Converts natural-language shopping text into structured intent.

## Product Search
- `GET /api/v1/products/search`
- Query params: `query`, `category`, `maxPrice`
- Returns semantic match groups with normalized products.

## Recommendations
- `POST /api/v1/recommendations/rank`
- Body: query, budget, and product groups
- Returns weighted ranking results with explanation and score breakdown.

## Review Summarization
- `POST /api/v1/reviews/summarize`
- Body: `productId`, `productTitle`, and review text array
- Returns pros, cons, common complaints, overall opinion, and sentiment.

## Price Tracking
- `POST /api/v1/prices/track`
- `GET /api/v1/prices/{productId}/trend`
- Records historical prices and returns price analytics.

## User Activity
- `POST /api/v1/users/me/search-history`
- `GET /api/v1/users/me/search-history`
- `POST /api/v1/users/me/wishlist`
- `GET /api/v1/users/me/wishlist`
- `DELETE /api/v1/users/me/wishlist/{productId}`
- `GET /api/v1/users/me/dashboard`

## Public vs Protected
- Public: health, auth, AI query understanding, product search, recommendations, reviews, and price tracking during development.
- Protected: profile and user activity endpoints.

## Design Notes
- Controllers are intentionally thin.
- DTOs isolate transport shape from persistence models.
- Public endpoints are versioned to support future service extraction.
