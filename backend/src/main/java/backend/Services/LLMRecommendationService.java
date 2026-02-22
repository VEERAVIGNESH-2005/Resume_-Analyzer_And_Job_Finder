package backend.Services;

import backend.DTO.RecommendationsDTO;
import backend.DTO.RecommendationsDTO.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.*;

@Service
public class LLMRecommendationService {

    @Value("${groq.api.key}")
    private String groqApiKey;

    private static final String GROQ_API_URL = "https://api.groq.com/openai/v1/chat/completions";

    public RecommendationsDTO generateRecommendations(String roleName, List<String> matchedSkills, 
                                                      List<String> missingSkills, double fitScore) {

        if (missingSkills.isEmpty()) {
            return createEmptyRecommendations();
        }

        String prompt = buildPrompt(roleName, matchedSkills, missingSkills, fitScore);
        String llmResponse = callGroqAPI(prompt);
        
        return parseRecommendations(llmResponse, missingSkills);
    }

    private String callGroqAPI(String prompt) {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(groqApiKey);

        Map<String, Object> requestBody = Map.of(
                "model", "llama-3.3-70b-versatile",
                "messages", List.of(
                        Map.of("role", "system", "content", "You are a career advisor. Provide structured recommendations in JSON format."),
                        Map.of("role", "user", "content", prompt)
                ),
                "temperature", 0.7,
                "max_tokens", 2500
        );

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(GROQ_API_URL, entity, Map.class);
            Map<String, Object> responseBody = response.getBody();

            if (responseBody != null && responseBody.containsKey("choices")) {
                List<Map<String, Object>> choices = (List<Map<String, Object>>) responseBody.get("choices");
                if (!choices.isEmpty()) {
                    Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                    return (String) message.get("content");
                }
            }
        } catch (Exception e) {
            System.err.println("LLM API Error: " + e.getMessage());
        }

        return "";
    }

    private String buildPrompt(String roleName, List<String> matchedSkills, 
                               List<String> missingSkills, double fitScore) {
        
        return String.format(
            "Role: %s\nFit Score: %.1f%%\nMatched Skills: %s\nMissing Skills: %s\n\n" +
            "Provide exactly 3 courses with REAL URLs, 3 projects, 3 certifications with URLs, and a learning path.\n" +
            "IMPORTANT: Include descriptions explaining WHY each recommendation helps for this role.\n\n" +
            "Format as JSON:\n" +
            "{\n" +
            "  \"courses\": [\n" +
            "    {\n" +
            "      \"title\": \"Course name\",\n" +
            "      \"platform\": \"Udemy/Coursera\",\n" +
            "      \"url\": \"https://www.udemy.com/course/...\",\n" +
            "      \"duration\": \"X hours\",\n" +
            "      \"description\": \"Why this course helps for %s role\"\n" +
            "    }\n" +
            "  ],\n" +
            "  \"projects\": [\n" +
            "    {\n" +
            "      \"title\": \"Project name\",\n" +
            "      \"description\": \"What to build\",\n" +
            "      \"technologies\": [\"Tech1\", \"Tech2\"],\n" +
            "      \"whyThisHelps\": \"How this project demonstrates skills for %s role\"\n" +
            "    }\n" +
            "  ],\n" +
            "  \"certifications\": [\n" +
            "    {\n" +
            "      \"name\": \"Certification name\",\n" +
            "      \"provider\": \"Provider name\",\n" +
            "      \"level\": \"Professional/Associate\",\n" +
            "      \"url\": \"https://...\",\n" +
            "      \"description\": \"Why this certification is valuable for %s role\"\n" +
            "    }\n" +
            "  ],\n" +
            "  \"learningPath\": {\n" +
            "    \"steps\": [\"Step 1\", \"Step 2\", \"Step 3\", \"Step 4\"],\n" +
            "    \"estimatedTime\": \"X-Y weeks\"\n" +
            "  }\n" +
            "}",
            roleName, fitScore, String.join(", ", matchedSkills), String.join(", ", missingSkills),
            roleName, roleName, roleName
        );
    }

    private RecommendationsDTO parseRecommendations(String llmResponse, List<String> missingSkills) {
        try {
            // Try to extract JSON from response
            String jsonStr = extractJSON(llmResponse);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(jsonStr, RecommendationsDTO.class);
        } catch (Exception e) {
            // Fallback to manual parsing
            return createFallbackRecommendations(missingSkills);
        }
    }

    private String extractJSON(String response) {
        int start = response.indexOf("{");
        int end = response.lastIndexOf("}");
        if (start != -1 && end != -1) {
            return response.substring(start, end + 1);
        }
        return response;
    }

    private RecommendationsDTO createFallbackRecommendations(List<String> missingSkills) {
        RecommendationsDTO recommendations = new RecommendationsDTO();
        
        // Courses
        List<CourseRecommendation> courses = new ArrayList<>();
        for (int i = 0; i < Math.min(3, missingSkills.size()); i++) {
            String skill = missingSkills.get(i);
            courses.add(new CourseRecommendation(
                skill + " Fundamentals",
                "Udemy",
                "https://www.udemy.com/courses/search/?q=" + skill.toLowerCase().replace(" ", "+"),
                "10-15 hours",
                "Master " + skill + " fundamentals to meet job requirements"
            ));
        }
        recommendations.setCourses(courses);
        
        // Projects
        List<ProjectRecommendation> projects = new ArrayList<>();
        for (int i = 0; i < Math.min(3, missingSkills.size()); i++) {
            String skill = missingSkills.get(i);
            projects.add(new ProjectRecommendation(
                "Build a project using " + skill,
                "Hands-on project to demonstrate " + skill + " skills",
                List.of(skill),
                "Demonstrates practical " + skill + " experience to employers"
            ));
        }
        recommendations.setProjects(projects);
        
        // Certifications
        List<CertificationRecommendation> certifications = new ArrayList<>();
        for (int i = 0; i < Math.min(3, missingSkills.size()); i++) {
            String skill = missingSkills.get(i);
            certifications.add(new CertificationRecommendation(
                skill + " Professional Certification",
                "Industry Standard",
                "Professional",
                "https://www.google.com/search?q=" + skill.toLowerCase().replace(" ", "+") + "+certification",
                "Validates your " + skill + " expertise to potential employers"
            ));
        }
        recommendations.setCertifications(certifications);
        
        // Learning Path
        LearningPathDTO learningPath = new LearningPathDTO(
            List.of(
                "Learn " + (missingSkills.isEmpty() ? "fundamentals" : missingSkills.get(0)),
                "Build practice projects",
                "Get certified",
                "Apply to real-world scenarios"
            ),
            "8-12 weeks"
        );
        recommendations.setLearningPath(learningPath);
        
        return recommendations;
    }

    private RecommendationsDTO createEmptyRecommendations() {
        RecommendationsDTO recommendations = new RecommendationsDTO();
        recommendations.setCourses(List.of());
        recommendations.setProjects(List.of());
        recommendations.setCertifications(List.of());
        recommendations.setLearningPath(new LearningPathDTO(
            List.of("You have all required skills! Consider advanced topics."),
            "N/A"
        ));
        return recommendations;
    }
}
