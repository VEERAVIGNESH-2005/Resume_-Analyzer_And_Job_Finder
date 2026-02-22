# 🚀 Installation Instructions

## Prerequisites

- Node.js 18+ installed
- npm or yarn package manager
- Backend running on http://localhost:8080 (optional - can use mock data)

## Step-by-Step Installation

### 1. Navigate to Frontend Directory

```bash
cd "Resume Analyzer Project/frontend"
```

### 2. Install Dependencies

```bash
npm install
```

This will install:
- ✅ React 19.2.0
- ✅ Axios 1.13.3
- ✅ Tailwind CSS 3.4.17
- ✅ PostCSS & Autoprefixer
- ✅ Vite 7.2.4

**Expected output:**
```
added 234 packages in 15s
```

### 3. Verify Installation

```bash
npm list --depth=0
```

**Should show:**
```
frontend@0.0.0
├── axios@1.13.3
├── react@19.2.0
├── react-dom@19.2.0
├── tailwindcss@3.4.17
└── vite@7.2.4
```

### 4. Start Development Server

```bash
npm run dev
```

**Expected output:**
```
  VITE v7.2.4  ready in 500 ms

  ➜  Local:   http://localhost:5173/
  ➜  Network: use --host to expose
  ➜  press h + enter to show help
```

### 5. Open in Browser

Navigate to: **http://localhost:5173**

You should see the AI Resume Analyzer interface!

## Troubleshooting

### Issue: "npm: command not found"

**Solution:** Install Node.js from https://nodejs.org/

### Issue: "Port 5173 already in use"

**Solution:** Kill the process or change port in `vite.config.js`:

```javascript
export default defineConfig({
  plugins: [react()],
  server: {
    port: 3000 // Change to any available port
  }
})
```

### Issue: Tailwind styles not loading

**Solution:** 
1. Ensure `tailwind.config.js` exists
2. Ensure `postcss.config.js` exists
3. Restart dev server: `npm run dev`

### Issue: "Cannot find module 'axios'"

**Solution:** Reinstall dependencies:

```bash
rm -rf node_modules package-lock.json
npm install
```

### Issue: Backend connection fails

**Solution:** 
1. Check if backend is running on port 8080
2. Enable "Use mock data" checkbox in UI
3. Or update API URL in `src/Services/api.js`

## Verify Everything Works

### Test 1: UI Loads
- ✅ Page loads without errors
- ✅ Header shows "AI Resume Analyzer"
- ✅ Upload section is visible

### Test 2: File Upload
- ✅ Can select PDF/DOCX file
- ✅ File name appears after selection
- ✅ Can remove file

### Test 3: Mock Data
- ✅ Check "Use mock data" checkbox
- ✅ Upload any PDF/DOCX
- ✅ Click "Analyze Resume"
- ✅ See 5 job cards appear

### Test 4: Backend Integration (if backend running)
- ✅ Uncheck "Use mock data"
- ✅ Upload resume
- ✅ Click "Analyze Resume"
- ✅ See real job recommendations

## Project Structure After Installation

```
frontend/
├── node_modules/          # Dependencies (234 packages)
├── public/
│   └── vite.svg
├── src/
│   ├── Components/
│   │   ├── FileUpload.jsx
│   │   ├── JobCard.jsx
│   │   └── LoadingSpinner.jsx
│   ├── Pages/
│   │   └── Home.jsx
│   ├── Services/
│   │   └── api.js
│   ├── App.jsx
│   ├── main.jsx
│   └── index.css
├── .env.example
├── package.json
├── package-lock.json
├── tailwind.config.js
├── postcss.config.js
├── vite.config.js
└── README.md
```

## Environment Setup (Optional)

### Create .env file

```bash
cp .env.example .env
```

### Edit .env

```env
VITE_API_BASE_URL=http://localhost:8080/api
VITE_USE_MOCK_DATA=false
VITE_MAX_FILE_SIZE_MB=5
```

### Access in code

```javascript
const apiUrl = import.meta.env.VITE_API_BASE_URL;
```

## Build for Production

```bash
npm run build
```

**Output:** `dist/` folder with optimized files

### Preview Production Build

```bash
npm run preview
```

Opens at: **http://localhost:4173**

## Deploy to Production

### Option 1: Vercel

```bash
npm install -g vercel
vercel deploy
```

### Option 2: Netlify

```bash
npm install -g netlify-cli
netlify deploy --prod
```

### Option 3: Static Server

```bash
npm run build
# Copy dist/ folder to your web server
```

## Common Commands

```bash
# Install dependencies
npm install

# Start dev server
npm run dev

# Build for production
npm run build

# Preview production build
npm run preview

# Run linter
npm run lint

# Update dependencies
npm update

# Check for outdated packages
npm outdated
```

## Next Steps

1. ✅ Installation complete
2. ✅ Dev server running
3. ✅ UI loads successfully
4. 🎯 Test with mock data
5. 🎯 Connect to backend
6. 🎯 Upload real resume
7. 🎯 See job recommendations!

## Support

If you encounter issues:
1. Check the troubleshooting section above
2. Review `README.md` for detailed documentation
3. Check `COMMANDS.md` for command reference
4. Review `ARCHITECTURE.md` for component details

## Success! 🎉

Your frontend is now installed and running!

Open **http://localhost:5173** and start analyzing resumes!
