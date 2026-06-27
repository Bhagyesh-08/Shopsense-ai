export type QueryUnderstandingResponse = {
  originalQuery: string;
  normalizedQuery: string;
  category: string;
  minBudget: number | null;
  maxBudget: number | null;
  brands: string[];
  colors: string[];
  usageHints: string[];
  keywords: string[];
  intent: string;
  confidence: number;
  explanation: string;
};

export type ProductResponse = {
  id: string;
  title: string;
  price: number;
  originalPrice: number;
  rating: number;
  reviewCount: number;
  imageUrl: string;
  deliveryDays: number;
  store: string;
  category: string;
  description: string;
  features: string[];
  specifications: string[];
  productUrl: string;
  available: boolean;
  discountPercent: number;
};

export type ProductMatchGroupResponse = {
  canonicalKey: string;
  canonicalProduct: ProductResponse;
  variants: ProductResponse[];
  similarityScore: number;
};

export type ProductSearchResponse = {
  query: string;
  totalCandidates: number;
  matchedGroups: number;
  groups: ProductMatchGroupResponse[];
};

export type RankedRecommendationResponse = {
  rank: number;
  finalScore: number;
  breakdown: {
    ratingScore: number;
    reviewCountScore: number;
    priceValueScore: number;
    discountScore: number;
    deliverySpeedScore: number;
    popularityScore: number;
  };
  explanation: string;
  productGroup: ProductMatchGroupResponse;
};

export type RecommendationRankingResponse = {
  query: string;
  totalRanked: number;
  recommendations: RankedRecommendationResponse[];
};

export type ReviewSummaryResponse = {
  productId: string;
  productTitle: string;
  pros: string[];
  cons: string[];
  commonComplaints: string[];
  overallOpinion: string;
  sentimentScore: number;
  summary: string;
};

export type PriceTrendResponse = {
  productId: string;
  productTitle: string;
  currentPrice: number;
  lowestPrice: number;
  highestPrice: number;
  averagePrice: number;
  priceChangeAmount: number;
  priceChangePercent: number;
  history: {
    recordedAt: string;
    price: number;
    store: string;
  }[];
};

export type UserDashboardResponse = {
  userName: string;
  searchCount: number;
  wishlistCount: number;
  recentSearches: {
    createdAt: string;
    queryText: string;
    category: string | null;
    maxBudget: number | null;
    resultCount: number;
  }[];
  wishlistItems: {
    id: string;
    productId: string;
    productTitle: string;
    store: string;
    createdAt: string;
  }[];
  insight: string;
};
