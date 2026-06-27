import { NavLink } from 'react-router-dom';
import type { ReactNode } from 'react';

const navItems = [
  { to: '/', label: 'Dashboard' },
  { to: '/search', label: 'Search' },
  { to: '/wishlist', label: 'Wishlist' },
  { to: '/history', label: 'History' },
  { to: '/prices', label: 'Prices' }
];

export function AppShell({ children }: { children: ReactNode }) {
  return (
    <div className="min-h-screen bg-[radial-gradient(circle_at_top,_rgba(72,97,183,0.16),_transparent_35%),linear-gradient(180deg,#f6f7fb_0%,#eef2fb_100%)] text-ink-900">
      <div className="mx-auto flex min-h-screen w-full max-w-7xl flex-col px-4 py-4 lg:px-8">
        <header className="mb-6 rounded-[28px] border border-white/70 bg-white/75 px-5 py-4 shadow-glow backdrop-blur-xl lg:px-6">
          <div className="flex flex-col gap-4 lg:flex-row lg:items-center lg:justify-between">
            <div>
              <p className="font-display text-xs uppercase tracking-[0.32em] text-ink-500">AI Commerce Assistant</p>
              <h1 className="mt-2 text-2xl font-semibold text-ink-900 lg:text-3xl">Intelligent commerce, not just catalog search.</h1>
            </div>
            <div className="rounded-full border border-coral-200 bg-coral-50 px-4 py-2 text-sm font-medium text-coral-800">
              Natural language search + ranking + explanations
            </div>
          </div>
          <nav className="mt-5 flex flex-wrap gap-2">
            {navItems.map((item) => (
              <NavLink
                key={item.to}
                to={item.to}
                className={({ isActive }) =>
                  [
                    'rounded-full px-4 py-2 text-sm font-medium transition',
                    isActive
                      ? 'bg-ink-900 text-white shadow-lg shadow-ink-900/10'
                      : 'bg-ink-100 text-ink-700 hover:bg-ink-200'
                  ].join(' ')
                }
              >
                {item.label}
              </NavLink>
            ))}
          </nav>
        </header>
        <main className="flex-1">{children}</main>
      </div>
    </div>
  );
}
