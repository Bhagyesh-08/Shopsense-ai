import { api } from './api';
import type {
  PriceTrendResponse,
  ProductSearchResponse,
  QueryUnderstandingResponse,
  RecommendationRankingResponse,
  ReviewSummaryResponse,
  UserDashboardResponse
} from '../types/api';

export async function understandQuery(query: string) {
  const response = await api.post<QueryUnderstandingResponse>('/api/v1/ai/query/understand', { query });
  return response.data;
}

export async function searchProducts(query: string, category?: string, maxPrice?: number) {
  const response = await api.get<ProductSearchResponse>('/api/v1/products/search', {
    params: { query, category, maxPrice }
  });
  return response.data;
}

export async function rankRecommendations(query: string, maxBudget: number | null, groups: ProductSearchResponse['groups']) {
  const response = await api.post<RecommendationRankingResponse>('/api/v1/recommendations/rank', {
    query,
    maxBudget,
    groups
  });
  return response.data;
}

export async function summarizeReviews(productId: string, productTitle: string, reviews: string[]) {
  const response = await api.post<ReviewSummaryResponse>('/api/v1/reviews/summarize', {
    productId,
    productTitle,
    reviews
  });
  return response.data;
}

export async function getPriceTrend(productId: string) {
  const response = await api.get<PriceTrendResponse>(`/api/v1/prices/${productId}/trend`);
  return response.data;
}

export async function getDashboard() {
  const response = await api.get<UserDashboardResponse>('/api/v1/users/me/dashboard');
  return response.data;
}
