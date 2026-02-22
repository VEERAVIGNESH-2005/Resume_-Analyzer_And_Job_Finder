# 📝 Commands Reference

## Installation

```bash
# Install all dependencies
npm install

# Install specific package
npm install axios
npm install -D tailwindcss postcss autoprefixer
```

## Development

```bash
# Start dev server (http://localhost:5173)
npm run dev

# Build for production
npm run build

# Preview production build
npm run preview

# Run linter
npm run lint
```

## Project Structure Commands

```bash
# View project structure
tree /F

# Create new component
# Create file: src/Components/NewComponent.jsx

# Create new page
# Create file: src/Pages/NewPage.jsx
```

## Tailwind CSS

```bash
# Initialize Tailwind (already done)
npx tailwindcss init -p

# Watch for changes (automatic with Vite)
# No separate command needed
```

## Testing (Not Set Up Yet)

```bash
# Install testing libraries
npm install -D vitest @testing-library/react @testing-library/jest-dom

# Run tests
npm test
```

## Git Commands

```bash
# Initialize git (if not done)
git init

# Add all files
git add .

# Commit changes
git commit -m "Add React frontend with Tailwind CSS"

# Push to remote
git push origin main
```

## Troubleshooting

```bash
# Clear node_modules and reinstall
rm -rf node_modules package-lock.json
npm install

# Clear Vite cache
rm -rf node_modules/.vite

# Check for outdated packages
npm outdated

# Update packages
npm update
```

## Port Configuration

```bash
# Change dev server port (in vite.config.js)
# Add:
# server: {
#   port: 3000
# }
```

## Environment Variables

```bash
# Create .env file
cp .env.example .env

# Access in code
import.meta.env.VITE_API_BASE_URL
```

## Build Analysis

```bash
# Install bundle analyzer
npm install -D rollup-plugin-visualizer

# Add to vite.config.js and run build
npm run build
```

## Quick Start (One Command)

```bash
# Install and start
npm install && npm run dev
```

## Backend Integration

```bash
# Start backend (in backend folder)
cd ../backend
mvn spring-boot:run

# Start frontend (in frontend folder)
cd ../frontend
npm run dev
```

## Production Deployment

```bash
# Build
npm run build

# Test production build locally
npm run preview

# Deploy to Vercel
vercel deploy

# Deploy to Netlify
netlify deploy --prod
```

## Common Issues

### Port already in use
```bash
# Kill process on port 5173 (Windows)
netstat -ano | findstr :5173
taskkill /PID <PID> /F

# Kill process on port 5173 (Mac/Linux)
lsof -ti:5173 | xargs kill -9
```

### Tailwind not working
```bash
# Ensure Tailwind is installed
npm install -D tailwindcss postcss autoprefixer

# Restart dev server
npm run dev
```

### API CORS errors
```bash
# Add CORS configuration in Spring Boot backend
# @CrossOrigin(origins = "http://localhost:5173")
```

## Useful VS Code Extensions

- ES7+ React/Redux/React-Native snippets
- Tailwind CSS IntelliSense
- ESLint
- Prettier
- Auto Rename Tag

## Code Snippets

### Create new component
```javascript
import React from 'react';

const ComponentName = () => {
  return (
    <div>
      {/* Component content */}
    </div>
  );
};

export default ComponentName;
```

### API call pattern
```javascript
const [loading, setLoading] = useState(false);
const [data, setData] = useState(null);
const [error, setError] = useState(null);

const fetchData = async () => {
  setLoading(true);
  try {
    const response = await apiFunction();
    setData(response);
  } catch (err) {
    setError(err.message);
  } finally {
    setLoading(false);
  }
};
```
