import { Section } from '../components/Section';
import { sampleDashboard } from '../data/dashboardMock';

export function HistoryPage() {
  return (
    <Section eyebrow="History" title="Recent searches">
      <div className="space-y-4">
        {sampleDashboard.recentSearches.map((item) => (
          <article key={item.createdAt} className="rounded-[22px] border border-ink-200 bg-white p-5">
            <p className="text-base font-semibold text-ink-900">{item.queryText}</p>
            <div className="mt-3 flex flex-wrap gap-2 text-xs">
              <span className="rounded-full bg-ink-100 px-3 py-1 text-ink-700">{item.category ?? 'unknown'}</span>
              <span className="rounded-full bg-ink-100 px-3 py-1 text-ink-700">{item.resultCount} results</span>
              <span className="rounded-full bg-ink-100 px-3 py-1 text-ink-700">budget {item.maxBudget ? `₹${item.maxBudget}` : 'any'}</span>
            </div>
            <p className="mt-3 text-sm text-ink-500">{item.createdAt}</p>
          </article>
        ))}
      </div>
    </Section>
  );
}
