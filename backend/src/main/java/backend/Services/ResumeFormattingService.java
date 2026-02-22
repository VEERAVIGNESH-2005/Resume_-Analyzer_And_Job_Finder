package backend.Services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;

import backend.DTO.FormattedResumeDTO;

import java.util.List;
import java.util.Map;

@Service
public class ResumeFormattingService {

    @Value("${groq.api.key}")
    private String groqApiKey;

    private static final String GROQ_URL =
            "https://api.groq.com/openai/v1/chat/completions";

        private final ObjectMapper objectMapper =
            new ObjectMapper()
                    .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                    .configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);

    public FormattedResumeDTO formatResumeWithLLM(String cleanedText) {

        String prompt = buildPrompt(cleanedText);

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(groqApiKey);

        Map<String, Object> requestBody = Map.of(
                "model", "llama-3.1-8b-instant",
                "messages", List.of(
                        Map.of("role", "user", "content", prompt)
                ),
                "temperature", 0.2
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

        String llmJsonResponse = message.get("content").toString();
        llmJsonResponse = sanitizeJson(llmJsonResponse);

                System.out.println("========== RAW LLM RESPONSE ==========");
                System.out.println(llmJsonResponse);
                System.out.println("======================================");

        // 2️⃣ Convert JSON → DTO
          try {
            JsonNode rootNode = objectMapper.readTree(llmJsonResponse);
            return objectMapper.treeToValue(rootNode, FormattedResumeDTO.class);
        } catch (Exception e) {
            System.out.println("❌ JSON PARSING FAILED");
            System.out.println(llmJsonResponse);
            throw new RuntimeException("Failed to parse LLM response into DTO", e);
        }
    }

        private String sanitizeJson(String response) {
        return response
                .replaceAll("```json", "")
                .replaceAll("```", "")
                .trim();
        }

        private String buildPrompt(String cleanedText) 
        {
                return """
                You are a backend JSON generator.

                Return ONLY a valid JSON object.
                Do NOT add explanations, markdown, or extra text.

                VERY IMPORTANT RULES:

                EXPERIENCE FIELD RULES:
                        - Fill "experience" ONLY if the resume explicitly mentions
                          real company or organization experience.
                        - The entry MUST include a company name.
                        - Do NOT infer experience from projects, college work, or skills.
                        - If no company experience is explicitly present,
                          return "experience": [].

                PROJECTS FIELD RULES:
                        - Extract ONLY real projects explicitly mentioned in the resume.
                        - Do NOT invent projects.
                        - Each project MUST be returned in the following EXACT format:

                        "<Project Title> | Tech: <tech stack> | Description: <what the project does> | Problem Solved: <real-world problem it addresses>"

                        - The "Problem Solved" must be based on information present
                        or clearly implied in the resume text.
                        - If a real-world problem is NOT clear, write:
                        "Problem Solved: Not explicitly mentioned".

                SKILLS FIELD RULES:
                        - Extract ONLY technical and role-relevant skills.
                        - Categorize skills implicitly by clarity (no headings needed).
                        - Normalize skill names:
                        • Use standard industry names
                        • Merge similar skills (e.g., “REST APIs” → “RESTful API Design”)
                        - Return skills as a flat array of strings.
                

                EDUCATION FIELD RULES (STRICT SEPARATION):
                        - Separate education into TWO categories:
                        1. College Education
                        2. Schooling

                        - College Education:
                        • Include ONLY college, university, or higher education details
                        • Include degree, field, institution name, location, graduation year, and score if present
                        • Prefix each entry with: "College:"

                        - Schooling:
                        • Include ONLY school-level education (Higher Secondary, Secondary, SSLC, etc.)
                        • Include school name, location, duration, and score if present
                        • Prefix each entry with: "School:"

                        - Do NOT mix college and school information in the same entry.
                        - Do NOT infer missing education.
                        - Preserve original ordering (most recent first).

                        - Return all entries as strings in the "education" array.
                
                 SKILLS FIELD RULES (STRICT EXTRACTION):
                        - Extract ONLY skills that are explicitly mentioned in the resume text.
                        - Do NOT infer or assume any skill.
                        - Do NOT add skills based on projects, experience, or role names unless
                        the skill name is clearly written in the resume.

                        ALLOWED SKILL TYPES (ONLY IF EXPLICITLY PRESENT):
                        • Programming languages (e.g., Java, Python)
                        • Frameworks & libraries (e.g., Spring Boot, React)
                        • Databases (e.g., MySQL, MongoDB)
                        • Tools & platforms (e.g., Git, Docker)
                        • Core CS concepts (e.g., Data Structures, OOP)
                        • Domain skills (e.g., RESTful API Design)
                        • Soft skills (ONLY if explicitly written, e.g., "Problem Solving")

                        DO NOT INCLUDE:
                        • Inferred skills
                        • Implied skills
                        • Soft skills not literally mentioned
                        • Generic filler words (hardworking, passionate, enthusiastic)
                        • Duplicates or overlapping terms

                        NORMALIZATION RULES:
                        • Preserve the original skill meaning
                        • Use standard industry naming if the exact skill is mentioned
                        • Do NOT expand abbreviations unless written in the resume

                        OUTPUT FORMAT:
                        • Return skills as a flat JSON array of strings
                        • Maintain the order as they appear in the resume (if possible)

                EXPERIENCE RULE:
                        - Extract total years of professional experience ONLY if explicitly stated.
                        - Do NOT infer experience from projects or internships.
                        - If not mentioned, set experienceYears = 0.


                Schema:

                {
                "name": string,
                "email": string,
                "phone": string,
                "location": string,
                "summary": string,

                "skills": string[],
                "education": string[],
                "experience": string[],
                "projects": string[],
                "certifications": string[],
                "languages": string[],

                "githubLink": string,
                "linkedInLink": string,
                "leetcodeLink": string
                }

                Rules:
                - Do NOT invent data
                - Use "" or [] if missing
                - Output must start with { and end with }

                Resume Text:
                <<<
                %s
                >>>
                """.formatted(cleanedText);
        }

}
