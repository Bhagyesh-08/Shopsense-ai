import { Section } from '../components/Section';
import { StatCard } from '../components/StatCard';
import { sampleDashboard, sampleQuery, sampleRanking, sampleReviewSummary } from '../data/dashboardMock';

export function DashboardPage() {
  return (
    <div className="grid gap-6 xl:grid-cols-[1.1fr_0.9fr]">
      <div className="space-y-6">
        <section className="overflow-hidden rounded-[32px] bg-hero-grid p-6 text-white shadow-[0_30px_80px_rgba(16,23,46,0.24)] lg:p-8">
          <div className="max-w-2xl">
            <p className="text-xs font-semibold uppercase tracking-[0.3em] text-white/70">Dashboard</p>
            <h2 className="mt-4 text-4xl font-semibold leading-tight lg:text-5xl">
              Understand shopper intent, surface the right products, and explain every recommendation.
            </h2>
            <p className="mt-5 max-w-xl text-base leading-7 text-white/80">
              The frontend is wired to the same backend modules as the production architecture: natural-language query understanding, product search, semantic grouping, ranking, reviews, and activity history.
            </p>
          </div>
          <div className="mt-8 grid gap-4 sm:grid-cols-3">
            <StatCard label="Searches" value={String(sampleDashboard.searchCount)} note="Recent searches saved per user" accent="coral" />
            <StatCard label="Wishlist" value={String(sampleDashboard.wishlistCount)} note="Saved items ready for compare and price alerts" />
            <StatCard label="Confidence" value={`${Math.round(sampleQuery.confidence * 100)}%`} note="AI query understanding quality" accent="coral" />
          </div>
        </section>

        <Section eyebrow="Query Understanding" title="Natural language intent preview">
          <div className="grid gap-4 lg:grid-cols-2">
            <div className="rounded-[22px] bg-ink-900 p-5 text-white">
              <p className="text-xs uppercase tracking-[0.24em] text-white/60">Original Query</p>
              <p className="mt-3 text-lg leading-8">{sampleQuery.originalQuery}</p>
            </div>
            <div className="rounded-[22px] border border-ink-200 bg-ink-50 p-5">
              <p className="text-xs uppercase tracking-[0.24em] text-ink-500">Parsed Intent</p>
              <dl className="mt-4 grid gap-3 text-sm text-ink-700 sm:grid-cols-2">
                <div><dt className="font-semibold text-ink-900">Category</dt><dd>{sampleQuery.category}</dd></div>
                <div><dt className="font-semibold text-ink-900">Budget</dt><dd>₹{sampleQuery.maxBudget?.toLocaleString('en-IN')}</dd></div>
                <div><dt className="font-semibold text-ink-900">Color</dt><dd>{sampleQuery.colors.join(', ')}</dd></div>
                <div><dt className="font-semibold text-ink-900">Usage</dt><dd>{sampleQuery.usageHints.join(', ')}</dd></div>
                <div><dt className="font-semibold text-ink-900">Intent</dt><dd>{sampleQuery.intent}</dd></div>
                <div><dt className="font-semibold text-ink-900">Confidence</dt><dd>{Math.round(sampleQuery.confidence * 100)}%</dd></div>
              </dl>
            </div>
          </div>
        </Section>

        <Section eyebrow="Recommendation" title="Ranked products and explanation">
          <div className="space-y-4">
            {sampleRanking.recommendations.map((item) => (
              <article key={item.productGroup.canonicalKey} className="rounded-[24px] border border-ink-200 bg-white p-5">
                <div className="flex flex-wrap items-center justify-between gap-3">
                  <div>
                    <p className="text-xs uppercase tracking-[0.24em] text-ink-500">Rank {item.rank}</p>
                    <h3 className="mt-1 text-lg font-semibold text-ink-900">{item.productGroup.canonicalProduct.title}</h3>
                  </div>
                  <div className="rounded-full bg-coral-50 px-3 py-1 text-sm font-semibold text-coral-800">
                    Score {item.finalScore.toFixed(4)}
                  </div>
                </div>
                <p className="mt-3 text-sm leading-6 text-ink-600">{item.explanation}</p>
                <div className="mt-4 grid gap-3 sm:grid-cols-3 text-sm text-ink-700">
                  <div>Rating score: <span className="font-semibold text-ink-900">{item.breakdown.ratingScore.toFixed(2)}</span></div>
                  <div>Review score: <span className="font-semibold text-ink-900">{item.breakdown.reviewCountScore.toFixed(2)}</span></div>
                  <div>Value score: <span className="font-semibold text-ink-900">{item.breakdown.priceValueScore.toFixed(2)}</span></div>
                </div>
              </article>
            ))}
          </div>
        </Section>
      </div>

      <div className="space-y-6">
        <Section eyebrow="Activity" title="User dashboard snapshot">
          <div className="space-y-4">
            <div className="rounded-[22px] bg-ink-900 p-5 text-white">
              <p className="text-xs uppercase tracking-[0.24em] text-white/60">Insight</p>
              <p className="mt-3 text-base leading-7">{sampleDashboard.insight}</p>
            </div>
            <div>
              <p className="text-xs font-semibold uppercase tracking-[0.24em] text-ink-500">Recent searches</p>
              <ul className="mt-3 space-y-3">
                {sampleDashboard.recentSearches.map((item) => (
                  <li key={item.createdAt} className="rounded-[20px] border border-ink-200 bg-ink-50 p-4 text-sm text-ink-700">
                    <p className="font-semibold text-ink-900">{item.queryText}</p>
                    <p className="mt-1 text-xs uppercase tracking-[0.2em] text-ink-500">
                      {item.category ?? 'unknown'} · {item.resultCount} results · budget {item.maxBudget ? `₹${item.maxBudget}` : 'any'}
                    </p>
                  </li>
                ))}
              </ul>
            </div>
          </div>
        </Section>

        <Section eyebrow="Review Intelligence" title="Summary for the top product">
          <div className="space-y-4 text-sm text-ink-700">
            <p className="rounded-[22px] border border-coral-200 bg-coral-50 p-4 leading-7 text-coral-900">{sampleReviewSummary.summary}</p>
            <div className="grid gap-4 sm:grid-cols-2">
              <div>
                <p className="text-xs uppercase tracking-[0.24em] text-ink-500">Pros</p>
                <ul className="mt-2 space-y-2">
                  {sampleReviewSummary.pros.map((item) => <li key={item}>• {item}</li>)}
                </ul>
              </div>
              <div>
                <p className="text-xs uppercase tracking-[0.24em] text-ink-500">Cons</p>
                <ul className="mt-2 space-y-2">
                  {sampleReviewSummary.cons.map((item) => <li key={item}>• {item}</li>)}
                </ul>
              </div>
            </div>
          </div>
        </Section>
      </div>
    </div>
  );
}
