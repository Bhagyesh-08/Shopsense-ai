/** @type {import('tailwindcss').Config} */
export default {
  content: ['./index.html', './src/**/*.{ts,tsx}'],
  theme: {
    extend: {
      colors: {
        ink: {
          50: '#f6f7fb',
          100: '#e9ecf7',
          200: '#cfd7f1',
          300: '#aab8e6',
          400: '#7187cf',
          500: '#4861b7',
          600: '#314494',
          700: '#24336e',
          800: '#182347',
          900: '#10172e'
        },
        coral: {
          50: '#fff1ef',
          100: '#ffe1db',
          200: '#ffc1b6',
          300: '#ff9a88',
          400: '#ff6f59',
          500: '#f04b2e',
          600: '#cf341b',
          700: '#a92817',
          800: '#871f16',
          900: '#6f1d17'
        },
        sand: '#f5efe6'
      },
      boxShadow: {
        glow: '0 0 0 1px rgba(72, 97, 183, 0.15), 0 18px 50px rgba(16, 23, 46, 0.12)'
      },
      backgroundImage: {
        'hero-grid': 'radial-gradient(circle at top left, rgba(255,255,255,0.2), transparent 36%), linear-gradient(135deg, #10172e 0%, #182347 45%, #24336e 100%)'
      },
      fontFamily: {
        display: ['"Space Grotesk"', 'Inter', 'sans-serif'],
        body: ['"Plus Jakarta Sans"', 'Inter', 'sans-serif']
      }
    }
  },
  plugins: []
};
