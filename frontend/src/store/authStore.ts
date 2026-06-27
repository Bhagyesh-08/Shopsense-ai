import { create } from 'zustand';

type AuthState = {
  token: string | null;
  setToken: (token: string | null) => void;
  clearToken: () => void;
};

const persistedToken = localStorage.getItem('aica_token');

export const useAuthStore = create<AuthState>((set) => ({
  token: persistedToken,
  setToken: (token) => {
    if (token) {
      localStorage.setItem('aica_token', token);
    } else {
      localStorage.removeItem('aica_token');
    }
    set({ token });
  },
  clearToken: () => {
    localStorage.removeItem('aica_token');
    set({ token: null });
  }
}));
