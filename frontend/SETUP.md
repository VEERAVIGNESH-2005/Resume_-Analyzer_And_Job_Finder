# 🚀 Quick Setup Guide

## Step 1: Install Dependencies

```bash
cd frontend
npm install
```

This will install:
- React 19
- Tailwind CSS
- Axios
- PostCSS & Autoprefixer

## Step 2: Start Development Server

```bash
npm run dev
```

The app will open at: **http://localhost:5173**

## Step 3: Test the Application

### Option A: With Backend Running

1. Make sure your Spring Boot backend is running on `http://localhost:8080`
2. Upload a resume (PDF or DOCX)
3. Click "Analyze Resume"
4. See real job recommendations

### Option B: Without Backend (Mock Data)

1. Check the "Use mock data" checkbox
2. Upload any PDF/DOCX file
3. Click "Analyze Resume"
4. See 5 mock job recommendations

## 🎯 What You'll See

1. **Upload Section**: Drag-and-drop area for resume files
2. **Loading State**: Spinner while analyzing
3. **Job Cards**: Grid of matching jobs with:
   - Match percentage (color-coded progress bar)
   - Matching skills (green chips)
   - Missing skills (red chips)
   - Company and location info

## 🔧 Configuration

### Change Backend URL

Edit `src/Services/api.js`:

```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

### Enable CORS on Backend

Make sure your Spring Boot backend allows requests from `http://localhost:5173`

## 📱 Responsive Design

The UI works on:
- Desktop (3 columns)
- Tablet (2 columns)
- Mobile (1 column)

## 🎨 Customization

All styling is done with Tailwind CSS classes. No external CSS files needed.

To customize colors, edit the Tailwind classes in the components.

## 🐛 Troubleshooting

### "Failed to analyze resume"
- Check if backend is running on port 8080
- Enable "Use mock data" to test UI without backend

### File upload not working
- Ensure file is PDF or DOCX
- File size must be under 5MB

### Styles not loading
- Run `npm install` to ensure Tailwind is installed
- Restart dev server with `npm run dev`

## ✅ You're Ready!

The frontend is now set up and ready to use. Upload a resume and start matching jobs!
