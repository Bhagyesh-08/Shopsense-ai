import { Section } from '../components/Section';
import { sampleDashboard } from '../data/dashboardMock';

export function WishlistPage() {
  return (
    <Section eyebrow="Wishlist" title="Saved products">
      <div className="grid gap-4 lg:grid-cols-2">
        {sampleDashboard.wishlistItems.map((item) => (
          <article key={item.id} className="rounded-[22px] border border-ink-200 bg-ink-50 p-5">
            <p className="text-xs uppercase tracking-[0.24em] text-ink-500">{item.store}</p>
            <h3 className="mt-2 text-lg font-semibold text-ink-900">{item.productTitle}</h3>
            <p className="mt-2 text-sm text-ink-600">Product ID: {item.productId}</p>
            <p className="mt-3 text-xs uppercase tracking-[0.2em] text-ink-500">Saved on {item.createdAt}</p>
          </article>
        ))}
      </div>
    </Section>
  );
}
