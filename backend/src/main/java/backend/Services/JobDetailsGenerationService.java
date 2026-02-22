package backend.Services;

import backend.DTO.RankedJobDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class JobDetailsGenerationService {

    @Value("${groq.api.key}")
    private String groqApiKey;

    private static final String GROQ_URL = "https://api.groq.com/openai/v1/chat/completions";
    private final RestTemplate restTemplate = new RestTemplate();

    public String generateJobDetails(RankedJobDTO job) {
        String prompt = buildPrompt(job);
        return callGroqAPI(prompt);
    }

    private String buildPrompt(RankedJobDTO job) {
        int matchPercentage = (int) (job.getFinalScore() * 100);
        
        return """
You are a career advisor explaining why a candidate's resume matches a specific job.

JOB DETAILS:
- Title: %s
- Description: %s
- Required Skills: %s
- Minimum Experience: %d years
- Minimum Education: %s

MATCH ANALYSIS:
- Overall Match Score: %d%%
- Skill Match Score: %.0f%%
- Experience Match Score: %.0f%%
- Education Match Score: %.0f%%
- Semantic Similarity: %.0f%%

MATCHED SKILLS: %s
MISSING SKILLS: %s

Generate a natural, conversational explanation (3-4 paragraphs) covering:
1. Why this job is a good match (highlight strengths)
2. What skills align well with the requirements
3. What areas need improvement (missing skills)
4. Whether experience and education requirements are met

Keep it professional, encouraging, and actionable. Use "you" and "your" to address the candidate directly.
""".formatted(
            job.getJobTitle(),
            job.getJobDescription(),
            String.join(", ", job.getRequiredSkills()),
            job.getMinimumExperienceYears(),
            job.getMinimumEducationLevel(),
            matchPercentage,
            job.getSkillMatchScore() * 100,
            job.getExperienceMatchScore() * 100,
            job.getEducationMatchScore() * 100,
            job.getSemanticScore() * 100,
            job.getMatchingSkills().isEmpty() ? "None" : String.join(", ", job.getMatchingSkills()),
            job.getMissingSkills().isEmpty() ? "None" : String.join(", ", job.getMissingSkills())
        );
    }

    private String callGroqAPI(String prompt) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(groqApiKey);

        Map<String, Object> requestBody = Map.of(
            "model", "llama-3.1-8b-instant",
            "messages", List.of(
                Map.of("role", "user", "content", prompt)
            ),
            "temperature", 0.7,
            "max_tokens", 500
        );

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(GROQ_URL, entity, Map.class);
            List<Map<String, Object>> choices = (List<Map<String, Object>>) response.getBody().get("choices");
            Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
            return message.get("content").toString();
        } catch (Exception e) {
            return "Unable to generate detailed analysis at this time. Please try again later.";
        }
    }
}
