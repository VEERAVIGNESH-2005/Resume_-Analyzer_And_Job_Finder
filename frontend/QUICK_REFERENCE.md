# 🚀 Quick Reference Card

## 📦 Installation (3 Commands)

```bash
cd frontend
npm install
npm run dev
```

**Open:** http://localhost:5173

---

## 📁 File Structure (Key Files)

```
src/
├── Components/
│   ├── FileUpload.jsx      # Resume upload
│   ├── JobCard.jsx          # Job display
│   └── LoadingSpinner.jsx   # Loading state
├── Pages/
│   └── Home.jsx             # Main page
├── Services/
│   └── api.js               # API + mock data
└── App.jsx                  # Root component
```

---

## 🔌 API Configuration

**File:** `src/Services/api.js`

```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

**Endpoint:** `POST /api/match`

**Request:** FormData with 'file' field

**Response:**
```json
{
  "recommendedJobs": [
    {
      "jobId": "J001",
      "title": "Senior Developer",
      "finalScore": 0.92,
      "matchedSkills": ["React", "Node.js"],
      "missingSkills": ["Docker"]
    }
  ]
}
```

---

## 🎨 Key Components

### FileUpload
- Drag-and-drop support
- PDF/DOCX validation
- Max 5MB

### JobCard
- Match percentage
- Progress bar (color-coded)
- Skill chips (green/red)

### Home
- Main page logic
- API integration
- State management

---

## 🎯 Features

✅ Resume upload (drag-and-drop)
✅ File validation
✅ API integration
✅ Mock data mode
✅ Loading states
✅ Error handling
✅ Responsive design (mobile/tablet/desktop)
✅ Color-coded match scores
✅ Skill chips (matched/missing)

---

## 🎨 Color Scheme

- **Primary:** Blue-600
- **Success:** Green-500
- **Warning:** Yellow-500
- **Error:** Red-500
- **Background:** Blue-50 to Indigo-100 gradient

---

## 📱 Responsive Breakpoints

- **Mobile:** < 768px (1 column)
- **Tablet:** 768px - 1024px (2 columns)
- **Desktop:** > 1024px (3 columns)

---

## 🔧 Common Commands

```bash
# Install
npm install

# Dev server
npm run dev

# Build
npm run build

# Preview build
npm run preview

# Lint
npm run lint
```

---

## 🐛 Troubleshooting

### Backend not running?
✅ Enable "Use mock data" checkbox

### Port 5173 in use?
✅ Change port in `vite.config.js`

### Styles not loading?
✅ Restart: `npm run dev`

### API CORS error?
✅ Add CORS in Spring Boot backend

---

## 📊 Project Stats

- **Components:** 3
- **Pages:** 1
- **Services:** 1
- **Lines of Code:** ~500
- **Dependencies:** 5 main
- **Setup Time:** < 5 min

---

## ✅ Testing Checklist

- [ ] File upload works
- [ ] Mock data works
- [ ] Backend integration works
- [ ] Responsive on mobile
- [ ] Error handling works

---

## 🎓 Interview Points

✅ Clean component structure
✅ Proper error handling
✅ Loading states
✅ Responsive design
✅ API service layer
✅ Mock data for testing
✅ Well-commented code

---

## 📚 Documentation Files

- `README.md` - Overview
- `SETUP.md` - Quick setup
- `INSTALLATION.md` - Detailed install
- `ARCHITECTURE.md` - Component details
- `COMMANDS.md` - Command reference
- `SUMMARY.md` - Project summary
- `UI_MOCKUP.md` - UI design
- `CHECKLIST.md` - Implementation checklist
- `QUICK_REFERENCE.md` - This file

---

## 🚀 Quick Start

```bash
# 1. Install
npm install

# 2. Start
npm run dev

# 3. Open browser
# http://localhost:5173

# 4. Enable mock data checkbox

# 5. Upload any PDF/DOCX

# 6. Click "Analyze Resume"

# 7. See 5 job recommendations!
```

---

## 🎯 Key Features to Demo

1. **Drag-and-drop** file upload
2. **Mock data** toggle
3. **Loading spinner** during analysis
4. **Color-coded** match percentages
5. **Skill chips** (green for matched, red for missing)
6. **Responsive** grid layout
7. **Error handling** with user-friendly messages

---

## 🔗 Backend Integration

**Required:**
- Backend on `http://localhost:8080`
- CORS enabled for `http://localhost:5173`
- Endpoint: `POST /api/match`
- Accepts: `multipart/form-data`

---

## 📦 Dependencies

```json
{
  "axios": "^1.13.3",
  "react": "^19.2.0",
  "react-dom": "^19.2.0",
  "tailwindcss": "^3.4.17",
  "vite": "^7.2.4"
}
```

---

## ✨ What Makes This Interview-Ready?

1. **Clean Code** - Easy to read and understand
2. **Proper Structure** - Components, pages, services
3. **Error Handling** - User-friendly messages
4. **Loading States** - Good UX
5. **Responsive** - Works on all devices
6. **Documented** - Clear comments
7. **Minimal** - No over-engineering
8. **Professional** - Production-ready UI

---

## 🎉 You're Ready!

Everything is set up and documented.

**Just run:**
```bash
npm install && npm run dev
```

**Then open:** http://localhost:5173

**And start analyzing resumes!** 🚀
