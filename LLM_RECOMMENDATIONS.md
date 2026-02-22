# LLM-Powered Recommendations Feature

## Overview

After analyzing the fit between a resume and job role, the system now generates personalized recommendations using LLM (Groq API) to help candidates improve their skills.

## What It Provides

### 1. **Courses to Take**
Specific online courses with platform names (Udemy, Coursera, etc.)

### 2. **Projects to Build**
Hands-on project ideas to demonstrate missing skills

### 3. **Certifications**
Relevant certifications to strengthen the resume

### 4. **Learning Path**
Suggested order to learn skills (beginner to advanced)

## Example Response

### Request
```
POST /api/fit-checker
- file: resume.pdf
- role: "Java Developer"
```

### Response
```json
{
  "fitScore": 53.3,
  "decision": "Moderate Fit",
  "matchedSkills": ["Java", "Spring Boot", "MySQL", "Git"],
  "missingSkills": ["REST API", "Microservices", "Docker", "Kubernetes"],
  "explanation": "For the role of 'Java Developer', you matched 4 out of 8 required skills (53.3%). Good match, but consider improving: REST API, Microservices, Docker",
  "recommendations": "**Courses to Take:**\n1. REST API Design and Development - Udemy\n2. Microservices with Spring Boot - Coursera\n3. Docker Mastery - Udemy\n4. Kubernetes for Developers - Pluralsight\n\n**Projects to Build:**\n1. Build a RESTful API for a blog application\n2. Create a microservices-based e-commerce system\n3. Dockerize a Spring Boot application\n4. Deploy a multi-container app on Kubernetes\n\n**Certifications:**\n1. Oracle Certified Professional: Java SE Developer\n2. Docker Certified Associate\n3. Certified Kubernetes Application Developer (CKAD)\n\n**Learning Path:**\n1. Start with REST API fundamentals (2-3 weeks)\n2. Learn Microservices architecture (3-4 weeks)\n3. Master Docker containerization (2 weeks)\n4. Advance to Kubernetes orchestration (3-4 weeks)"
}
```

## How It Works

```
FitChecker Analysis
    ↓
Matched Skills: ["Java", "Spring Boot"]
Missing Skills: ["Docker", "Kubernetes"]
    ↓
LLMRecommendationService
    ↓
Build Prompt with:
- Role name
- Fit score
- Matched skills
- Missing skills
    ↓
Call Groq API (LLaMA 3.3 70B)
    ↓
Generate Personalized Recommendations
    ↓
Return to User
```

## Prompt Structure

The service sends a structured prompt to the LLM:

```
Role: Java Developer
Fit Score: 53.3%

Matched Skills: Java, Spring Boot, MySQL, Git
Missing Skills: REST API, Microservices, Docker, Kubernetes

Based on the missing skills, provide specific recommendations in the following format:

1. **Courses to Take**: Suggest 3-4 specific online courses
2. **Projects to Build**: Suggest 3-4 hands-on project ideas
3. **Certifications**: Suggest 2-3 relevant certifications
4. **Learning Path**: Provide a suggested order to learn these skills

Keep recommendations practical, specific, and actionable.
```

## Benefits

✅ **Personalized** - Based on actual skill gaps  
✅ **Actionable** - Specific courses and projects  
✅ **Structured** - Clear learning path  
✅ **Relevant** - Focused on missing skills  
✅ **Professional** - Industry-standard certifications  

## Configuration

Uses existing Groq API key from `application.properties`:

```properties
groq.api.key=your_groq_api_key_here
```

## API Model

- **Model**: `llama-3.3-70b-versatile`
- **Temperature**: 0.7 (balanced creativity)
- **Max Tokens**: 1000 (detailed recommendations)

## Error Handling

If LLM service fails:
```json
{
  "recommendations": "Unable to generate recommendations at this time."
}
```

## Testing

### Test Case 1: Low Fit Score
```
Missing Skills: ["Docker", "Kubernetes", "AWS", "Redis"]
Expected: Comprehensive learning path with beginner courses
```

### Test Case 2: High Fit Score
```
Missing Skills: ["Kafka"]
Expected: Advanced courses and certifications for single skill
```

### Test Case 3: No Missing Skills
```
Missing Skills: []
Expected: Congratulations message with optional advanced topics
```

## Sample Recommendations Output

```markdown
**Courses to Take:**
1. "REST API Design Best Practices" - Udemy (4.5★, 8 hours)
2. "Microservices Architecture" - Coursera (Specialization, 4 months)
3. "Docker for Developers" - Udemy (4.7★, 12 hours)
4. "Kubernetes Fundamentals" - Linux Foundation (Self-paced)

**Projects to Build:**
1. RESTful Blog API with authentication and CRUD operations
2. E-commerce microservices system with service discovery
3. Containerized Spring Boot app with Docker Compose
4. Deploy a scalable app on Kubernetes cluster

**Certifications:**
1. Oracle Certified Professional: Java SE 11 Developer
2. Docker Certified Associate (DCA)
3. Certified Kubernetes Application Developer (CKAD)

**Learning Path:**
Week 1-3: REST API fundamentals and best practices
Week 4-7: Microservices patterns and Spring Cloud
Week 8-9: Docker containerization and Docker Compose
Week 10-13: Kubernetes orchestration and deployment
```

## Performance

- **Response Time**: 2-5 seconds (LLM call)
- **Cost**: ~$0.001 per request (Groq pricing)
- **Quality**: High-quality, contextual recommendations

## Future Enhancements

1. Cache recommendations for common skill gaps
2. Add links to specific courses
3. Include estimated learning time
4. Suggest free vs paid resources
5. Add difficulty levels for each recommendation

## Done! 🎉

Your FitChecker now provides AI-powered career guidance!
