# AI Resume Analyzer - Frontend

A clean, minimal React frontend for the AI-based Resume Analyzer application.

## 🚀 Tech Stack

- **React 19** with Vite
- **Tailwind CSS** for styling
- **Axios** for API calls
- **No complex animations** - focus on functionality

## 📁 Project Structure

```
frontend/
├── src/
│   ├── Components/
│   │   ├── FileUpload.jsx      # Resume upload with drag-and-drop
│   │   ├── JobCard.jsx          # Individual job card display
│   │   └── LoadingSpinner.jsx   # Loading indicator
│   ├── Pages/
│   │   └── Home.jsx             # Main job matching page
│   ├── Services/
│   │   └── api.js               # API service + mock data
│   ├── App.jsx                  # Main app component
│   ├── main.jsx                 # Entry point
│   └── index.css                # Tailwind imports
├── tailwind.config.js
├── postcss.config.js
└── package.json
```

## 🛠️ Setup Instructions

### 1. Install Dependencies

```bash
cd frontend
npm install
```

### 2. Configure Backend URL

Edit `src/Services/api.js` and update the API base URL:

```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

### 3. Run Development Server

```bash
npm run dev
```

The app will be available at `http://localhost:5173`

## 🎯 Features

### Home Page (Job Matching)

- **Resume Upload**: Drag-and-drop or click to upload PDF/DOCX files
- **File Validation**: Max 5MB, only PDF/DOCX allowed
- **Loading State**: Spinner with status message during analysis
- **Job Cards**: Display top matching jobs with:
  - Job title, company, location
  - Match percentage with color-coded progress bar
  - Matching skills (green chips)
  - Missing skills (red chips)
  - Suitability status
  - "View Details" button

### Mock Data Mode

Toggle "Use mock data" checkbox to test the UI without a running backend.

## 🔌 API Integration

### Endpoint: POST `/api/match`

**Request:**
```javascript
FormData with 'file' field containing resume
```

**Expected Response:**
```json
{
  "recommendedJobs": [
    {
      "jobId": "J001",
      "title": "Senior Full Stack Developer",
      "company": "Tech Corp",
      "location": "San Francisco, CA",
      "finalScore": 0.92,
      "matchedSkills": ["React", "Node.js", "MongoDB"],
      "missingSkills": ["Docker", "Kubernetes"],
      "suitabilityStatus": "Highly Suitable"
    }
  ]
}
```

## 🎨 UI Design

- **Clean & Minimal**: No unnecessary animations
- **Card-based Layout**: Easy to scan job information
- **Responsive**: Works on desktop, tablet, and mobile
- **Color-coded**: Green for matches, red for gaps
- **Professional**: Suitable for interviews and demos

## 📝 Key Components

### FileUpload.jsx
- Drag-and-drop support
- File type and size validation
- Visual feedback for selected file

### JobCard.jsx
- Match percentage with progress bar
- Skill chips (matched/missing)
- Color-coded based on match score

### LoadingSpinner.jsx
- Simple CSS animation
- Status message during processing

### api.js
- Axios configuration
- Real API integration
- Mock data for testing

## 🚦 Running with Backend

1. Start your Spring Boot backend on port 8080
2. Ensure CORS is configured to allow `http://localhost:5173`
3. Run the frontend: `npm run dev`
4. Upload a resume and see real job recommendations

## 🧪 Testing Without Backend

1. Enable "Use mock data" checkbox
2. Upload any PDF/DOCX file
3. Click "Analyze Resume"
4. See 5 mock job recommendations

## 📦 Build for Production

```bash
npm run build
```

Output will be in the `dist/` folder.

## 🎓 Interview-Ready Code

- Clean component structure
- Proper error handling
- Loading states
- Responsive design
- Well-commented code
- No over-engineering

## 🔧 Customization

### Change Number of Jobs Displayed

Edit `Home.jsx`:
```javascript
<h2>Top {jobs.length} Matching Jobs</h2>
```

### Modify Color Scheme

Edit `JobCard.jsx` `getMatchColor()` function:
```javascript
if (percentage >= 80) return 'bg-green-500';
if (percentage >= 60) return 'bg-yellow-500';
return 'bg-orange-500';
```

### Add More Job Details

Extend `JobCard.jsx` to display additional fields from your backend response.

## 📄 License

MIT
