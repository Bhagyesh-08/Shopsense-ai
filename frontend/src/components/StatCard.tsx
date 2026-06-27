export function StatCard({
  label,
  value,
  note,
  accent = 'ink'
}: {
  label: string;
  value: string;
  note: string;
  accent?: 'ink' | 'coral';
}) {
  const accentClasses = accent === 'coral' ? 'border-coral-200 bg-coral-50 text-coral-900' : 'border-ink-200 bg-white text-ink-900';

  return (
    <div className={`rounded-[24px] border p-5 shadow-glow ${accentClasses}`}>
      <p className="text-xs font-semibold uppercase tracking-[0.24em] text-ink-500">{label}</p>
      <p className="mt-4 text-3xl font-semibold">{value}</p>
      <p className="mt-2 text-sm text-ink-600">{note}</p>
    </div>
  );
}
