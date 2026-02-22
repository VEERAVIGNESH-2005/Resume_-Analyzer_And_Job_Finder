package backend.Services;

import backend.DTO.SkillGapResultDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class LLMSkillGapService {

    @Value("${groq.api.key}")
    private String groqApiKey;

    private static final String GROQ_URL =
            "https://api.groq.com/openai/v1/chat/completions";

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public SkillGapResultDTO analyzeSkillGap(
            List<String> resumeSkills,
            List<String> resumeProjects,
            List<String> jobRequiredSkills) {

        String prompt = buildPrompt(resumeSkills, resumeProjects, jobRequiredSkills);

        return makeGroqRequestWithRetry(prompt);
    }

    private SkillGapResultDTO makeGroqRequestWithRetry(String prompt) {
        int maxRetries = 3;
        int retryDelay = 4000; // 4 seconds

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                return makeGroqRequest(prompt);
            } catch (Exception e) {
                if (e.getMessage().contains("429") && attempt < maxRetries) {
                    System.out.println("Rate limit hit, waiting " + retryDelay + "ms before retry " + attempt);
                    try {
                        Thread.sleep(retryDelay);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Request interrupted", ie);
                    }
                } else {
                    throw e;
                }
            }
        }
        throw new RuntimeException("Failed after " + maxRetries + " attempts");
    }

    private SkillGapResultDTO makeGroqRequest(String prompt) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(groqApiKey);

        Map<String, Object> requestBody = Map.of(
                "model", "llama-3.1-8b-instant",
                "messages", List.of(
                        Map.of("role", "user", "content", prompt)
                ),
                "temperature", 0.0
        );

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(requestBody, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(GROQ_URL, entity, Map.class);

        // Extract LLM JSON string from Groq response
        List<Map<String, Object>> choices =
                (List<Map<String, Object>>) response.getBody().get("choices");

        Map<String, Object> message =
                (Map<String, Object>) choices.get(0).get("message");

        String text = message.get("content").toString();

        // 🔑 Extract JSON only
        String jsonOnly = extractJson(text);

        System.out.println("LLM Skill Gap JSON:");
        System.out.println(jsonOnly);

        try {
        return objectMapper.readValue(jsonOnly, SkillGapResultDTO.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse skill gap JSON", e);
        }
    }

    // ---------------- PROMPT ----------------

        private String buildPrompt(
        List<String> resumeSkills,
        List<String> resumeProjects,
        List<String> jobSkills) {

    return """
You are a STRICT, NON-INTELLIGENT skill comparison engine.
You must behave like a deterministic program, NOT like a human.

Your task:
Compute the intersection between Job Required Skills and Resume Evidence.

DEFINITIONS:
- Resume Evidence = Resume Skills + explicitly mentioned technologies in Resume Projects
- Job Required Skills = the ONLY allowed source for matchedSkills

INPUT:

Resume Skills (exact list):
%s

Resume Projects (exact text, may contain technologies):
%s

Job Required Skills (exact list):
%s

ABSOLUTE RULES (DO NOT VIOLATE):
1. matchedSkills MUST contain ONLY values taken EXACTLY from Job Required Skills.
2. DO NOT add any skill that is NOT present in Job Required Skills.
3. DO NOT infer skills.
4. DO NOT generalize skills.
5. DO NOT expand skills.
6. DO NOT add related, similar, implied, or assumed skills.
7. If a job skill is NOT explicitly present in Resume Skills OR clearly written in Resume Projects → it is MISSING.
8. If ZERO job skills match → matchedSkills MUST be an empty array [].
9. Order of matchedSkills should follow Job Required Skills order.
10. Output MUST be valid JSON and NOTHING ELSE.

ALLOWED NORMALIZATION (ONLY THESE):
- "React" == "React.js"
- "REST APIs" == "RESTful API Design"

ALLOWED REASONING (VERY IMPORTANT):
- You MAY treat generic technical terms as evidence of a specific skill ONLY if they are in the SAME DOMAIN.
- Examples of ALLOWED reasoning:
  - "APIs" → REST APIs
  - "REST APIs" → RESTful API Design
  - "Backend APIs" → REST APIs
  - "JS" → JavaScript
  - "React.js" → React

DISALLOWED REASONING (DO NOT DO THESE):
- Do NOT treat databases as interchangeable (MySQL ≠ SQL, MongoDB ≠ SQL)
- Do NOT treat languages as interchangeable (Java ≠ Python)
- Do NOT infer tools not mentioned (Spring Boot ≠ Docker)
- Do NOT generalize roles (Frontend ≠ Backend)

DISALLOWED:
- Adding new skills
- Explaining decisions
- Markdown
- Extra text
- Comments

Must->ifAny of the Skill Array is empty just return Empty

OUTPUT FORMAT (EXACT):
{"matchedSkills":[],"missingSkills":[]}
""".formatted(resumeSkills, resumeProjects, jobSkills);
}


    // ---------------- JSON EXTRACTOR ----------------

    private String extractJson(String response) {
        int start = response.indexOf('{');
        int end = response.lastIndexOf('}');
        if (start == -1 || end == -1 || start > end) {
            throw new RuntimeException("No valid JSON found in LLM response");
        }
        return response.substring(start, end + 1);
    }
}
