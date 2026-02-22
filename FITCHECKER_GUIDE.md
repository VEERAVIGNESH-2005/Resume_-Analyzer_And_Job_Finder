# FitChecker Feature - Complete Guide

## Overview

The FitChecker feature allows users to upload a resume and check how well it fits a specific job role from your database.

## Architecture

```
Resume Upload + Role Name
    ↓
Parse Resume (PDF/DOCX)
    ↓
Clean Text
    ↓
Format with LLM (Extract Skills)
    ↓
Fetch Job Role from MongoDB (job_roles collection)
    ↓
Match Skills with Weightage
    ↓
Calculate Fit Score
    ↓
Return JSON Response
```

## API Endpoint

**POST** `/api/fit-checker`

**Parameters:**
- `file` (multipart/form-data) - Resume file (PDF or DOCX)
- `role` (string) - Job role name (must exist in database)

## Sample Job Role Document

Add this to your `job_roles` collection in MongoDB:

```json
{
  "roleName": "Java Developer",
  "category": "Backend Development",
  "requiredSkills": [
    "Java",
    "Spring Boot",
    "REST API",
    "MySQL",
    "Git",
    "Microservices",
    "Docker",
    "Kubernetes"
  ],
  "optionalSkills": [
    "AWS",
    "Redis",
    "Kafka"
  ],
  "skillWeightage": {
    "Java": 10,
    "Spring Boot": 10,
    "REST API": 8,
    "MySQL": 7,
    "Git": 5,
    "Microservices": 8,
    "Docker": 6,
    "Kubernetes": 6
  },
  "minimumEducation": "Bachelor's Degree",
  "minimumExperienceYears": 2
}
```

## Add Sample Roles to MongoDB

```bash
mongosh

use resume_analyzer

# Java Developer
db.job_roles.insertOne({
  "roleName": "Java Developer",
  "category": "Backend Development",
  "requiredSkills": ["Java", "Spring Boot", "REST API", "MySQL", "Git", "Microservices", "Docker", "Kubernetes"],
  "optionalSkills": ["AWS", "Redis", "Kafka"],
  "skillWeightage": {
    "Java": 10,
    "Spring Boot": 10,
    "REST API": 8,
    "MySQL": 7,
    "Git": 5,
    "Microservices": 8,
    "Docker": 6,
    "Kubernetes": 6
  },
  "minimumEducation": "Bachelor's Degree",
  "minimumExperienceYears": 2
})

# React Developer
db.job_roles.insertOne({
  "roleName": "React Developer",
  "category": "Frontend Development",
  "requiredSkills": ["React", "JavaScript", "HTML", "CSS", "TypeScript", "Redux", "Git"],
  "optionalSkills": ["Next.js", "Tailwind CSS", "Jest"],
  "skillWeightage": {
    "React": 10,
    "JavaScript": 10,
    "HTML": 5,
    "CSS": 5,
    "TypeScript": 8,
    "Redux": 7,
    "Git": 5
  },
  "minimumEducation": "Bachelor's Degree",
  "minimumExperienceYears": 1
})

# Data Scientist
db.job_roles.insertOne({
  "roleName": "Data Scientist",
  "category": "Data Science",
  "requiredSkills": ["Python", "Machine Learning", "Pandas", "NumPy", "SQL", "Statistics", "Data Visualization"],
  "optionalSkills": ["TensorFlow", "PyTorch", "AWS", "Spark"],
  "skillWeightage": {
    "Python": 10,
    "Machine Learning": 10,
    "Pandas": 7,
    "NumPy": 6,
    "SQL": 8,
    "Statistics": 9,
    "Data Visualization": 6
  },
  "minimumEducation": "Master's Degree",
  "minimumExperienceYears": 2
})
```

## Testing with Postman

### Request

**Method:** POST  
**URL:** `http://localhost:8080/api/fit-checker`

**Form Data:**
- Key: `file` | Type: File | Value: [Select your resume.pdf]
- Key: `role` | Type: Text | Value: `Java Developer`

### Expected Response

```json
{
  "fitScore": 75.0,
  "decision": "Strong Fit",
  "matchedSkills": [
    "Java",
    "Spring Boot",
    "REST API",
    "MySQL",
    "Git"
  ],
  "missingSkills": [
    "Microservices",
    "Docker",
    "Kubernetes"
  ],
  "explanation": "For the role of 'Java Developer', you matched 5 out of 8 required skills (75.0%). Excellent match! You have most of the required skills."
}
```

## Scoring Logic

### 1. Skill Matching
- Each required skill has a weightage (1-10)
- Resume skills are normalized (lowercase, special chars removed)
- Matched skills contribute their weight to the score

### 2. Fit Score Calculation
```
Fit Score = (Matched Weight / Total Weight) × 100
```

Example:
- Total Weight: 60 (sum of all skill weights)
- Matched Weight: 45 (sum of matched skill weights)
- Fit Score: (45/60) × 100 = 75%

### 3. Decision Categories
- **Strong Fit**: ≥ 75%
- **Moderate Fit**: 50-74%
- **Weak Fit**: 25-49%
- **Not Suitable**: < 25%

## Error Handling

### Role Not Found
```json
{
  "error": "Role 'Python Developer' not found in database"
}
```

### Invalid File
```json
{
  "error": "Only PDF or DOCX files are allowed"
}
```

## Integration with Frontend

```javascript
const checkFit = async (resumeFile, roleName) => {
  const formData = new FormData();
  formData.append('file', resumeFile);
  formData.append('role', roleName);

  const response = await fetch('http://localhost:8080/api/fit-checker', {
    method: 'POST',
    body: formData
  });

  return await response.json();
};
```

## Complete Flow Example

1. **User uploads resume** (resume.pdf)
2. **User selects role** ("Java Developer")
3. **Backend processes:**
   - Extracts text from PDF
   - Cleans text
   - Formats with LLM → Gets skills: ["Java", "Spring Boot", "MySQL", "Git", "Python"]
   - Fetches "Java Developer" role from MongoDB
   - Matches skills:
     - ✅ Java (weight: 10)
     - ✅ Spring Boot (weight: 10)
     - ❌ REST API (weight: 8)
     - ✅ MySQL (weight: 7)
     - ✅ Git (weight: 5)
     - ❌ Microservices (weight: 8)
     - ❌ Docker (weight: 6)
     - ❌ Kubernetes (weight: 6)
   - Calculates: (10+10+7+5) / 60 = 53.3%
4. **Returns result:**
   ```json
   {
     "fitScore": 53.3,
     "decision": "Moderate Fit",
     "matchedSkills": ["Java", "Spring Boot", "MySQL", "Git"],
     "missingSkills": ["REST API", "Microservices", "Docker", "Kubernetes"],
     "explanation": "For the role of 'Java Developer', you matched 4 out of 8 required skills (53.3%). Good match, but consider improving: REST API, Microservices, Docker"
   }
   ```

## Troubleshooting

**Issue:** Role not found
- **Solution:** Check role name spelling (case-sensitive)
- **Verify:** `db.job_roles.find({roleName: "Java Developer"})`

**Issue:** All skills showing as missing
- **Solution:** Check skill normalization (remove special characters)
- **Example:** "C++" becomes "c", "Node.js" becomes "nodejs"

**Issue:** Score always 0
- **Solution:** Ensure skillWeightage map exists in job role document

## Next Steps

1. ✅ Add more job roles to database
2. ✅ Test with different resumes
3. ✅ Integrate with frontend UI
4. ✅ Add optional skills bonus scoring
5. ✅ Implement experience/education checks

## Ready to Test! 🚀

Your FitChecker is complete and ready to use!
