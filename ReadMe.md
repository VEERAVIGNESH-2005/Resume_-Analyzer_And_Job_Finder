# Resume Analyzer + Job Recommendation System

AI-powered resume analysis and job matching system using Spring Boot, React, MongoDB, and semantic search.

## Features

✅ **Resume Parsing** - Extract text from PDF/DOCX files  
✅ **AI Resume Formatting** - Structure resume data using LLM  
✅ **Job Storage** - MongoDB with embedded vector embeddings  
✅ **Semantic Search** - Find matching jobs using cosine similarity  
✅ **Smart Ranking** - Multi-factor scoring (semantic + skills + experience + education)  
✅ **Skill Gap Analysis** - Identify missing skills for each job  

## Tech Stack

### Backend
- Java 21
- Spring Boot 3.2.0
- MongoDB
- Sentence Transformers (384-dim embeddings)
- Apache Tika (document parsing)
- Groq API (LLM)

### Frontend
- React 18
- Vite
- TailwindCSS
- Axios

## Prerequisites

- Java 21+
- Node.js 18+
- MongoDB 6.0+
- Python 3.8+ (for embedding service)

## Setup

### 1. Clone Repository
```bash
git clone <your-repo-url>
cd Resume-Analyzer-Project
```

### 2. Backend Setup

```bash
cd backend

# Copy and configure application.properties
cp src/main/resources/application.properties.example src/main/resources/application.properties

# Edit application.properties and add your Groq API key
# groq.api.key=your_actual_key_here

# Install dependencies and run
mvn clean install
mvn spring-boot:run
```

Backend runs on: `http://localhost:8080`

### 3. Start Embedding Service

```bash
cd backend/src/main/java/backend/Embedding_service

# Install dependencies
pip install flask sentence-transformers flask-cors

# Run service
python embed.py
```

Embedding service runs on: `http://localhost:5001`

### 4. Start MongoDB

```bash
mongod
```

MongoDB runs on: `mongodb://localhost:27017`

### 5. Frontend Setup

```bash
cd frontend

# Install dependencies
npm install

# Run development server
npm run dev
```

Frontend runs on: `http://localhost:5173`

## API Endpoints

### Job Management
- `POST /api/mongo/jobs` - Create job with embeddings
- `GET /api/mongo/jobs` - Get all jobs
- `POST /api/mongo/jobs/migrate` - Migrate jobs from JSON to MongoDB

### Resume Processing
- `POST /api/resume/upload` - Parse and format resume
- `POST /api/match` - Match resume with jobs (returns top 10)

### Job Details
- `POST /api/job-details` - Get detailed job explanation

## Project Structure

```
Resume-Analyzer-Project/
├── backend/
│   ├── src/main/java/backend/
│   │   ├── Controllers/      # REST endpoints
│   │   ├── Services/         # Business logic
│   │   ├── Models/           # MongoDB documents
│   │   ├── Repository/       # MongoDB repositories
│   │   ├── DTO/              # Data transfer objects
│   │   └── Utils/            # Helper utilities
│   └── src/main/resources/
│       ├── application.properties.example
│       └── Job/Jobdb.json    # Initial job data
├── frontend/
│   └── src/
│       ├── components/       # React components
│       ├── pages/            # Page components
│       └── services/         # API services
└── README.md
```

## Usage

### 1. Add Jobs to MongoDB

**Option A: Single Job**
```bash
POST http://localhost:8080/api/mongo/jobs
Content-Type: application/json

{
  "jobTitle": "Senior Java Developer",
  "jobDescription": "Build microservices...",
  "jobType": "Full-time",
  "requiredSkills": ["Java", "Spring Boot", "MongoDB"],
  "minimumEducationLevel": "Bachelor's Degree",
  "minimumExperienceYears": 5
}
```

**Option B: Bulk Migration**
```bash
POST http://localhost:8080/api/mongo/jobs/migrate
```

### 2. Upload Resume and Get Matches

```bash
POST http://localhost:8080/api/match
Content-Type: multipart/form-data
file: [your-resume.pdf]
```

Response: Top 10 ranked jobs with scores

## Configuration

### application.properties
```properties
# Groq API Key (get from https://console.groq.com)
groq.api.key=your_key_here

# MongoDB
spring.data.mongodb.uri=mongodb://localhost:27017/resume_analyzer
```

### Embedding Service
- Model: `sentence-transformers/all-MiniLM-L6-v2`
- Dimensions: 384
- Port: 5001

## Architecture

```
Resume Upload
    ↓
Parse (Tika) → Clean → Format (LLM)
    ↓
Create Query (Skills + Projects)
    ↓
Generate Query Embedding
    ↓
Fetch All Jobs from MongoDB (with embeddings)
    ↓
Calculate Cosine Similarity
    ↓
Rank Jobs (Semantic + Skills + Experience + Education)
    ↓
Return Top 10 Matches
```

## Scoring Formula

```
Final Score = (0.5 × Semantic Score) + 
              (0.3 × Skill Match Score) + 
              (0.1 × Experience Score) + 
              (0.1 × Education Score)
```

## MongoDB Schema

```javascript
{
  "_id": ObjectId,
  "jobTitle": String,
  "jobDescription": String,
  "jobType": String,
  "requiredSkills": [String],
  "minimumEducationLevel": String,
  "minimumExperienceYears": Number,
  "embeddingChunks": [
    {
      "chunkText": String,
      "vector": [Number] // 384 dimensions
    }
  ]
}
```

## Troubleshooting

**MongoDB Connection Error**
```bash
# Start MongoDB
mongod
```

**Embedding Service Error**
```bash
# Check if running on port 5001
curl http://localhost:5001/health
```

**Groq API Error**
- Verify API key in application.properties
- Check rate limits

## License

MIT

## Contributors

[Your Name]
