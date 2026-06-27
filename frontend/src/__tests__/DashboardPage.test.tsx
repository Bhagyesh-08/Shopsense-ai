import { render, screen } from '@testing-library/react';
import { DashboardPage } from '../pages/DashboardPage';

describe('DashboardPage', () => {
  it('renders the main commerce dashboard sections', () => {
    render(<DashboardPage />);

    expect(screen.getByText(/Natural language intent preview/i)).toBeInTheDocument();
    expect(screen.getByText(/Ranked products and explanation/i)).toBeInTheDocument();
    expect(screen.getByText(/User dashboard snapshot/i)).toBeInTheDocument();
  });
});
