import { Section } from '../components/Section';
import { ProductCard } from '../components/ProductCard';
import { sampleSearch } from '../data/dashboardMock';

export function SearchPage() {
  return (
    <div className="space-y-6">
      <Section eyebrow="Search" title="Semantic product results">
        <div className="space-y-4">
          {sampleSearch.groups.map((group) => (
            <ProductCard key={group.canonicalKey} group={group} />
          ))}
        </div>
      </Section>
    </div>
  );
}
