# 📐 Component Architecture

## Component Hierarchy

```
App.jsx
└── Home.jsx (Main Page)
    ├── FileUpload.jsx (Resume Upload)
    ├── LoadingSpinner.jsx (Loading State)
    └── JobCard.jsx (x5 - Job Results)
```

## Data Flow

```
User uploads resume
    ↓
FileUpload component validates file
    ↓
Home component calls API (api.js)
    ↓
Backend processes resume
    ↓
API returns job recommendations
    ↓
Home component renders JobCard for each job
```

## Component Details

### 1. App.jsx
- **Purpose**: Root component
- **State**: None
- **Props**: None
- **Renders**: Home page

### 2. Home.jsx
- **Purpose**: Main job matching interface
- **State**: 
  - `selectedFile` - Uploaded resume file
  - `loading` - API call status
  - `jobs` - Array of job recommendations
  - `error` - Error messages
  - `useMockData` - Toggle for mock data
- **Functions**:
  - `handleFileSelect()` - Receives file from FileUpload
  - `handleAnalyze()` - Triggers API call
- **Renders**: FileUpload, LoadingSpinner, JobCard[]

### 3. FileUpload.jsx
- **Purpose**: Resume file upload with drag-and-drop
- **Props**:
  - `onFileSelect(file)` - Callback when file is selected
  - `disabled` - Disable during loading
- **State**:
  - `dragActive` - Drag-and-drop visual feedback
  - `selectedFile` - Currently selected file
- **Validation**:
  - File type: PDF or DOCX only
  - File size: Max 5MB

### 4. JobCard.jsx
- **Purpose**: Display single job recommendation
- **Props**:
  - `job` - Job object with all details
- **Displays**:
  - Job title, company, location
  - Match percentage (0-100%)
  - Progress bar (color-coded)
  - Matched skills (green chips)
  - Missing skills (red chips)
  - Suitability status
  - "View Details" button

### 5. LoadingSpinner.jsx
- **Purpose**: Loading indicator
- **Props**: None
- **Animation**: CSS spin animation
- **Message**: "Analyzing your resume..."

## API Service (api.js)

### Functions

#### analyzeResume(file)
- **Purpose**: Upload resume to backend
- **Method**: POST
- **Endpoint**: `/api/match`
- **Request**: FormData with file
- **Returns**: Promise with job recommendations

#### getMockJobRecommendations()
- **Purpose**: Return mock data for testing
- **Returns**: Promise with 5 sample jobs
- **Delay**: 2 seconds (simulates API call)

## State Management

**No Redux or Context API** - Simple component state is sufficient for this application.

State is managed in `Home.jsx` and passed down as props.

## Styling Approach

**Tailwind CSS** - All styling done with utility classes:
- No separate CSS files (except index.css for Tailwind imports)
- Responsive classes: `md:`, `lg:` prefixes
- Hover states: `hover:` prefix
- Transitions: `transition-colors`, `transition-shadow`

## Color Scheme

- **Primary**: Blue (`bg-blue-600`)
- **Success**: Green (`bg-green-500`)
- **Warning**: Yellow (`bg-yellow-500`)
- **Error**: Red (`bg-red-500`)
- **Neutral**: Gray shades

## Responsive Breakpoints

- **Mobile**: Default (1 column)
- **Tablet**: `md:` - 768px+ (2 columns)
- **Desktop**: `lg:` - 1024px+ (3 columns)

## Error Handling

1. **File Validation**: Alert for invalid file type/size
2. **API Errors**: Display error message in red box
3. **No Results**: Show empty state with icon
4. **Network Errors**: Suggest enabling mock data

## Future Enhancements (Not Implemented)

- Job detail modal/page
- Filter/sort jobs
- Save favorite jobs
- Export results as PDF
- Multiple resume comparison
- Authentication

## Performance Considerations

- **No unnecessary re-renders**: Proper key props on lists
- **Lazy loading**: Not needed for 5-10 jobs
- **Debouncing**: Not needed (single upload action)
- **Memoization**: Not needed (simple components)

## Accessibility

- Semantic HTML elements
- Alt text for icons (emoji used for simplicity)
- Keyboard navigation support
- Color contrast ratios met
- Focus states on interactive elements

## Browser Support

- Chrome/Edge (latest)
- Firefox (latest)
- Safari (latest)
- Mobile browsers (iOS Safari, Chrome Mobile)

## Testing Strategy (Not Implemented)

Recommended tests:
- File upload validation
- API call success/failure
- Job card rendering
- Loading states
- Error messages

## Deployment

Build command: `npm run build`
Output: `dist/` folder
Serve with: Any static file server (Nginx, Vercel, Netlify)
