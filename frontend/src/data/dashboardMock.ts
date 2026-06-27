import type { ProductSearchResponse, QueryUnderstandingResponse, RecommendationRankingResponse, ReviewSummaryResponse, UserDashboardResponse } from '../types/api';

export const sampleQuery: QueryUnderstandingResponse = {
  originalQuery: 'I need a black laptop bag under ₹3000 for college',
  normalizedQuery: 'i need a black laptop bag under ₹3000 for college',
  category: 'backpack',
  minBudget: 0,
  maxBudget: 3000,
  brands: [],
  colors: ['black'],
  usageHints: ['college'],
  keywords: ['laptop', 'bag', 'college'],
  intent: 'budget_search',
  confidence: 0.89,
  explanation: 'Intent detected as budget search; category=backpack; budget up to ₹3000; colors=black; usage=college'
};

export const sampleSearch: ProductSearchResponse = {
  query: sampleQuery.originalQuery,
  totalCandidates: 4,
  matchedGroups: 2,
  groups: [
    {
      canonicalKey: 'backpack-black-laptop-bag',
      similarityScore: 0.91,
      canonicalProduct: {
        id: '1',
        title: 'Black Laptop Backpack',
        price: 1799,
        originalPrice: 2499,
        rating: 4.3,
        reviewCount: 2110,
        imageUrl: 'https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=900',
        deliveryDays: 3,
        store: 'Myntra',
        category: 'backpack',
        description: 'College backpack with laptop sleeve and water-resistant finish',
        features: ['Laptop compartment', 'Water resistant', 'Padded straps'],
        specifications: ['Capacity: 30L', 'Material: Polyester'],
        productUrl: '#',
        available: true,
        discountPercent: 28
      },
      variants: []
    },
    {
      canonicalKey: 'shoes-running-daily-jogging',
      similarityScore: 0.87,
      canonicalProduct: {
        id: '2',
        title: 'Running Shoes for Daily Jogging',
        price: 2999,
        originalPrice: 3999,
        rating: 4.4,
        reviewCount: 1540,
        imageUrl: 'https://images.unsplash.com/photo-1542291026-5eec264c26ff?w=900',
        deliveryDays: 2,
        store: 'Ajio',
        category: 'shoes',
        description: 'Comfortable running shoes for daily workouts',
        features: ['Breathable mesh', 'Cushioned sole', 'Lightweight build'],
        specifications: ['Type: Running', 'Closure: Lace-up'],
        productUrl: '#',
        available: true,
        discountPercent: 25
      },
      variants: []
    }
  ]
};

export const sampleRanking: RecommendationRankingResponse = {
  query: sampleSearch.query,
  totalRanked: 2,
  recommendations: [
    {
      rank: 1,
      finalScore: 0.8724,
      explanation: 'Recommended because it combines strong customer rating, healthy review volume, competitive discount, and validated across multiple stores.',
      breakdown: {
        ratingScore: 0.86,
        reviewCountScore: 0.82,
        priceValueScore: 0.71,
        discountScore: 0.28,
        deliverySpeedScore: 0.38,
        popularityScore: 0.76
      },
      productGroup: sampleSearch.groups[0]
    },
    {
      rank: 2,
      finalScore: 0.8111,
      explanation: 'Recommended because it combines strong customer rating, healthy review volume, and fast delivery.',
      breakdown: {
        ratingScore: 0.88,
        reviewCountScore: 0.79,
        priceValueScore: 0.52,
        discountScore: 0.25,
        deliverySpeedScore: 0.52,
        popularityScore: 0.69
      },
      productGroup: sampleSearch.groups[1]
    }
  ]
};

export const sampleReviewSummary: ReviewSummaryResponse = {
  productId: '1',
  productTitle: 'Black Laptop Backpack',
  pros: ['Comfortable', 'Durable', 'Water resistant'],
  cons: ['Fit', 'Delivery'],
  commonComplaints: ['Material', 'Support'],
  overallOpinion: 'Mostly positive with a few concerns worth checking before purchase.',
  sentimentScore: 0.78,
  summary: 'Summary for Black Laptop Backpack: positive themes include Comfortable, Durable, Water resistant; concerns include Fit, Delivery; recurring complaints: Material, Support; sentiment score=0.78'
};

export const sampleDashboard: UserDashboardResponse = {
  userName: 'Alex',
  searchCount: 14,
  wishlistCount: 4,
  recentSearches: [
    { createdAt: '2026-06-27T10:12:00Z', queryText: 'gaming headphones under ₹5000', category: 'headphones', maxBudget: 5000, resultCount: 8 },
    { createdAt: '2026-06-27T09:40:00Z', queryText: 'white running shoes for daily jogging', category: 'shoes', maxBudget: 4000, resultCount: 6 }
  ],
  wishlistItems: [
    { id: '1', productId: '1', productTitle: 'Black Laptop Backpack', store: 'Myntra', createdAt: '2026-06-27T10:20:00Z' },
    { id: '2', productId: '2', productTitle: 'Running Shoes for Daily Jogging', store: 'Ajio', createdAt: '2026-06-27T10:22:00Z' }
  ],
  insight: 'User has active saved items, which is a good signal for price alerts and comparison features.'
};
