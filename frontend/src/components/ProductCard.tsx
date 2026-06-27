import type { ProductMatchGroupResponse } from '../types/api';

export function ProductCard({ group }: { group: ProductMatchGroupResponse }) {
  const product = group.canonicalProduct;

  return (
    <article className="overflow-hidden rounded-[28px] border border-white/80 bg-white shadow-glow transition hover:-translate-y-1 hover:shadow-2xl hover:shadow-ink-900/10">
      <div className="grid gap-0 lg:grid-cols-[220px_1fr]">
        <div className="relative min-h-[220px] bg-ink-100">
          <img src={product.imageUrl} alt={product.title} className="h-full w-full object-cover" />
          <div className="absolute left-4 top-4 rounded-full bg-white/90 px-3 py-1 text-xs font-semibold text-ink-800">
            {product.store}
          </div>
        </div>
        <div className="p-5 lg:p-6">
          <div className="flex flex-wrap items-start justify-between gap-3">
            <div>
              <p className="text-xs font-semibold uppercase tracking-[0.22em] text-ink-500">{product.category}</p>
              <h3 className="mt-2 text-xl font-semibold text-ink-900">{product.title}</h3>
            </div>
            <div className="rounded-full bg-ink-900 px-3 py-1 text-sm font-semibold text-white">
              {Math.round(group.similarityScore * 100)}% match
            </div>
          </div>

          <p className="mt-3 text-sm leading-6 text-ink-600">{product.description}</p>

          <div className="mt-5 flex flex-wrap items-center gap-3 text-sm">
            <span className="font-semibold text-ink-900">₹{product.price.toLocaleString('en-IN')}</span>
            <span className="text-ink-500 line-through">₹{product.originalPrice.toLocaleString('en-IN')}</span>
            <span className="rounded-full bg-coral-50 px-3 py-1 font-semibold text-coral-700">{product.discountPercent}% off</span>
            <span className="rounded-full bg-ink-100 px-3 py-1 text-ink-700">{product.rating} ★</span>
            <span className="rounded-full bg-ink-100 px-3 py-1 text-ink-700">{product.reviewCount.toLocaleString('en-IN')} reviews</span>
          </div>

          <div className="mt-5 grid gap-3 sm:grid-cols-2">
            <div>
              <p className="text-xs font-semibold uppercase tracking-[0.2em] text-ink-500">Features</p>
              <ul className="mt-2 space-y-1 text-sm text-ink-700">
                {product.features.slice(0, 3).map((feature) => (
                  <li key={feature}>• {feature}</li>
                ))}
              </ul>
            </div>
            <div>
              <p className="text-xs font-semibold uppercase tracking-[0.2em] text-ink-500">Why it surfaced</p>
              <p className="mt-2 text-sm text-ink-700">Semantic match score {Math.round(group.similarityScore * 100)}% across title, specs, and store variants.</p>
            </div>
          </div>
        </div>
      </div>
    </article>
  );
}
