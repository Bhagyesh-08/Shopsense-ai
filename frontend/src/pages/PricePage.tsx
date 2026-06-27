import { Section } from '../components/Section';
import { sampleSearch } from '../data/dashboardMock';

export function PricePage() {
  const trend = {
    productId: sampleSearch.groups[0].canonicalProduct.id,
    productTitle: sampleSearch.groups[0].canonicalProduct.title,
    currentPrice: sampleSearch.groups[0].canonicalProduct.price,
    lowestPrice: 1699,
    highestPrice: 2499,
    averagePrice: 1920,
    priceChangeAmount: -150,
    priceChangePercent: -8.1,
    history: [
      { recordedAt: '2026-06-21T10:00:00Z', price: 2299, store: 'Myntra' },
      { recordedAt: '2026-06-24T10:00:00Z', price: 1899, store: 'Myntra' },
      { recordedAt: '2026-06-27T10:00:00Z', price: 1799, store: 'Myntra' }
    ]
  };

  return (
    <Section eyebrow="Price Tracking" title={trend.productTitle}>
      <div className="grid gap-4 md:grid-cols-4">
        {[
          ['Current', `₹${trend.currentPrice}`],
          ['Lowest', `₹${trend.lowestPrice}`],
          ['Highest', `₹${trend.highestPrice}`],
          ['Average', `₹${trend.averagePrice}`]
        ].map(([label, value]) => (
          <div key={label} className="rounded-[22px] border border-ink-200 bg-ink-50 p-5">
            <p className="text-xs uppercase tracking-[0.24em] text-ink-500">{label}</p>
            <p className="mt-3 text-2xl font-semibold text-ink-900">{value}</p>
          </div>
        ))}
      </div>

      <div className="mt-6 rounded-[24px] border border-ink-200 bg-white p-5">
        <p className="text-xs uppercase tracking-[0.24em] text-ink-500">Price Movement</p>
        <p className="mt-3 text-lg font-semibold text-ink-900">
          {trend.priceChangeAmount < 0 ? 'Price dropped' : 'Price increased'} by ₹{Math.abs(trend.priceChangeAmount)} ({trend.priceChangePercent}%).
        </p>
        <div className="mt-4 space-y-3">
          {trend.history.map((point) => (
            <div key={point.recordedAt} className="flex items-center justify-between rounded-[18px] bg-ink-50 px-4 py-3 text-sm">
              <span className="text-ink-700">{point.recordedAt}</span>
              <span className="font-semibold text-ink-900">₹{point.price}</span>
            </div>
          ))}
        </div>
      </div>
    </Section>
  );
}
