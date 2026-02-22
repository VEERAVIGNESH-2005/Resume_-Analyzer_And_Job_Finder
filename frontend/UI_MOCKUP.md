# 🎨 UI Mockup Description

## Page Layout

```
┌─────────────────────────────────────────────────────────────┐
│  🎯 AI Resume Analyzer                                      │
│  Upload your resume and find the best matching jobs        │
└─────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│  Upload Your Resume                                         │
│                                                             │
│  ┌───────────────────────────────────────────────────────┐ │
│  │                        📄                             │ │
│  │                                                       │ │
│  │     Drop your resume here or click to browse         │ │
│  │     Supports PDF and DOCX (Max 5MB)                  │ │
│  │                                                       │ │
│  └───────────────────────────────────────────────────────┘ │
│                                                             │
│  ☐ Use mock data (for testing without backend)             │
│                                                             │
│  ┌───────────────────────────────────────────────────────┐ │
│  │              Analyze Resume                           │ │
│  └───────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│  Top 5 Matching Jobs                                        │
│  Based on your skills and experience                        │
└─────────────────────────────────────────────────────────────┘

┌──────────────────┐  ┌──────────────────┐  ┌──────────────────┐
│ Senior Full      │  │ Frontend         │  │ Backend          │
│ Stack Developer  │  │ Developer        │  │ Engineer         │
│ Tech Corp        │  │ StartupXYZ       │  │ Enterprise Inc   │
│ 📍 San Francisco │  │ 📍 Remote        │  │ 📍 New York      │
│                  │  │                  │  │                  │
│ Match Score      │  │ Match Score      │  │ Match Score      │
│ 92%              │  │ 85%              │  │ 78%              │
│ ████████████░░   │  │ ████████░░░░░░   │  │ ███████░░░░░░░   │
│                  │  │                  │  │                  │
│ ✅ Matching      │  │ ✅ Matching      │  │ ✅ Matching      │
│ React Node.js    │  │ React JavaScript │  │ Node.js MongoDB  │
│ MongoDB REST     │  │ CSS HTML         │  │ REST APIs        │
│                  │  │                  │  │                  │
│ ❌ Missing       │  │ ❌ Missing       │  │ ❌ Missing       │
│ Docker K8s       │  │ TypeScript Next  │  │ PostgreSQL Redis │
│                  │  │                  │  │                  │
│ Highly Suitable  │  │ Suitable         │  │ Suitable         │
│                  │  │                  │  │                  │
│ [View Details]   │  │ [View Details]   │  │ [View Details]   │
└──────────────────┘  └──────────────────┘  └──────────────────┘

┌──────────────────┐  ┌──────────────────┐
│ React Developer  │  │ Software         │
│ Digital Agency   │  │ Engineer         │
│ 📍 Austin, TX    │  │ Innovation Labs  │
│                  │  │ 📍 Seattle, WA   │
│ Match Score      │  │                  │
│ 72%              │  │ Match Score      │
│ ██████░░░░░░░░   │  │ 68%              │
│                  │  │ █████░░░░░░░░░   │
│ ✅ Matching      │  │                  │
│ React JavaScript │  │ ✅ Matching      │
│ Git              │  │ JavaScript Git   │
│                  │  │ REST APIs        │
│ ❌ Missing       │  │                  │
│ Redux GraphQL    │  │ ❌ Missing       │
│ Jest             │  │ Python AWS CI/CD │
│                  │  │                  │
│ Moderately       │  │ Moderately       │
│ Suitable         │  │ Suitable         │
│                  │  │                  │
│ [View Details]   │  │ [View Details]   │
└──────────────────┘  └──────────────────┘

┌─────────────────────────────────────────────────────────────┐
│  © 2026 AI Resume Analyzer. Built with React + Spring Boot │
└─────────────────────────────────────────────────────────────┘
```

## Color Scheme

### Header
- Background: White
- Text: Gray-800 (dark)
- Shadow: Subtle

### Main Background
- Gradient: Blue-50 to Indigo-100

### Upload Section
- Background: White
- Border: Dashed Gray-300
- Hover: Blue-50 with Blue-500 border

### Analyze Button
- Background: Blue-600
- Hover: Blue-700
- Disabled: Gray-400

### Job Cards
- Background: White
- Shadow: Medium, increases on hover
- Border-radius: Large (rounded-lg)

### Progress Bars
- 80-100%: Green-500 (Excellent match)
- 60-79%: Yellow-500 (Good match)
- 0-59%: Orange-500 (Fair match)

### Skill Chips
- Matched: Green-100 background, Green-700 text
- Missing: Red-100 background, Red-700 text
- Border-radius: Full (pill shape)

### Loading Spinner
- Color: Blue-600
- Animation: Spin

## Responsive Breakpoints

### Mobile (< 768px)
```
┌─────────────┐
│   Header    │
└─────────────┘
┌─────────────┐
│   Upload    │
└─────────────┘
┌─────────────┐
│   Job 1     │
└─────────────┘
┌─────────────┐
│   Job 2     │
└─────────────┘
┌─────────────┐
│   Job 3     │
└─────────────┘
```

### Tablet (768px - 1024px)
```
┌─────────────────────────┐
│        Header           │
└─────────────────────────┘
┌─────────────────────────┐
│        Upload           │
└─────────────────────────┘
┌───────────┐ ┌───────────┐
│  Job 1    │ │  Job 2    │
└───────────┘ └───────────┘
┌───────────┐ ┌───────────┐
│  Job 3    │ │  Job 4    │
└───────────┘ └───────────┘
```

### Desktop (> 1024px)
```
┌─────────────────────────────────────┐
│             Header                  │
└─────────────────────────────────────┘
┌─────────────────────────────────────┐
│             Upload                  │
└─────────────────────────────────────┘
┌──────────┐ ┌──────────┐ ┌──────────┐
│  Job 1   │ │  Job 2   │ │  Job 3   │
└──────────┘ └──────────┘ └──────────┘
┌──────────┐ ┌──────────┐
│  Job 4   │ │  Job 5   │
└──────────┘ └──────────┘
```

## Loading State

```
┌─────────────────────────────────────┐
│                                     │
│              ⟳                      │
│       (spinning animation)          │
│                                     │
│    Analyzing your resume...         │
│    This may take a few moments      │
│                                     │
└─────────────────────────────────────┘
```

## Empty State

```
┌─────────────────────────────────────┐
│                                     │
│              📋                     │
│                                     │
│         No Results Yet              │
│                                     │
│   Upload your resume to get         │
│   personalized job recommendations  │
│                                     │
└─────────────────────────────────────┘
```

## Error State

```
┌─────────────────────────────────────┐
│  ⚠️ Failed to analyze resume.       │
│  Please check if the backend is     │
│  running or enable mock data.       │
└─────────────────────────────────────┘
```

## Interactions

### File Upload
1. **Hover**: Border changes to blue, background to light blue
2. **Drag over**: Border becomes solid blue
3. **File selected**: Shows filename and size
4. **Remove**: Click "Remove file" link

### Analyze Button
1. **Default**: Blue background
2. **Hover**: Darker blue
3. **Disabled**: Gray, cursor not-allowed
4. **Loading**: Shows "Analyzing..." text

### Job Cards
1. **Default**: White with shadow
2. **Hover**: Shadow increases (lift effect)
3. **View Details**: Button hover darkens

### Progress Bar
1. **Animation**: Smooth width transition
2. **Color**: Based on percentage
3. **Text**: Bold percentage on right

## Typography

- **Headers**: Bold, large (text-2xl, text-3xl)
- **Body**: Regular, medium (text-base)
- **Labels**: Medium weight (font-medium)
- **Small text**: text-sm
- **Chips**: text-xs

## Spacing

- **Padding**: Consistent 4-6 units
- **Margins**: 4-8 units between sections
- **Gaps**: 2-6 units between elements
- **Max width**: 7xl (1280px) for content

## Shadows

- **Cards**: shadow-md (medium)
- **Hover**: shadow-lg (large)
- **Header**: shadow-sm (small)

## Border Radius

- **Cards**: rounded-lg (8px)
- **Buttons**: rounded-lg (8px)
- **Chips**: rounded-full (pill)
- **Progress bars**: rounded-full

This creates a clean, professional, and user-friendly interface!
