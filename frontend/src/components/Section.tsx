import type { ReactNode } from 'react';

export function Section({ title, eyebrow, children }: { title: string; eyebrow: string; children: ReactNode }) {
  return (
    <section className="rounded-[28px] border border-white/70 bg-white/80 p-5 shadow-glow backdrop-blur-xl lg:p-6">
      <div className="mb-5">
        <p className="text-xs font-semibold uppercase tracking-[0.24em] text-ink-500">{eyebrow}</p>
        <h2 className="mt-2 text-2xl font-semibold text-ink-900">{title}</h2>
      </div>
      {children}
    </section>
  );
}
