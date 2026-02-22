package backend.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import backend.DTO.FinalInterviewReport;
import backend.Models.Interaction;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
public class InterviewLLMService {

    @Value("${groq.api.key}")
    private String groqApiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Data
    @AllArgsConstructor
    public static class EvaluationResult {
        private int score;
        private String feedback;
    }

    public EvaluationResult evaluateAnswer(String question, String answer) {
        String prompt = String.format(
            "Evaluate this interview answer on a scale of 1-10.\n\nQuestion: %s\n\nAnswer: %s\n\n" +
            "Respond in JSON format: {\"score\": <number>, \"feedback\": \"<brief feedback>\"}",
            question, answer
        );

        String response = callGroqAPI(prompt);
        return parseEvaluation(response);
    }

    public String generateFollowUp(String originalQuestion) {
        String prompt = String.format(
            "The candidate struggled with this question: \"%s\"\n\n" +
            "Generate a simpler follow-up question to help them demonstrate basic understanding.",
            originalQuestion
        );

        return callGroqAPI(prompt);
    }

    private String callGroqAPI(String prompt) {
        try {
            String url = "https://api.groq.com/openai/v1/chat/completions";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(groqApiKey);

            String requestBody = String.format(
                "{\"model\":\"llama-3.3-70b-versatile\",\"messages\":[{\"role\":\"user\",\"content\":\"%s\"}],\"temperature\":0.7}",
                prompt.replace("\"", "\\\"").replace("\n", "\\n")
            );

            HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

            JsonNode root = objectMapper.readTree(response.getBody());
            return root.path("choices").get(0).path("message").path("content").asText();

        } catch (Exception e) {
            throw new RuntimeException("Groq API call failed: " + e.getMessage());
        }
    }

    private EvaluationResult parseEvaluation(String response) {
        try {
            JsonNode json = objectMapper.readTree(response);
            int score = json.path("score").asInt(5);
            String feedback = json.path("feedback").asText("No feedback provided");
            return new EvaluationResult(score, feedback);
        } catch (Exception e) {
            return new EvaluationResult(5, response);
        }
    }
        public FinalInterviewReport generateFinalReport(
        List<Interaction> interactions,
        String role,
        String jobDescription
        ) {

            double total = 0;
        for (Interaction i : interactions) {
            total += i.getScore();
        }

        double average = interactions.isEmpty()
                ? 0
                : total / interactions.size();

        double finalScore = average * 10;

        // ✅ ADD THIS BLOCK
        StringBuilder sb = new StringBuilder();

        for (Interaction i : interactions) {
            sb.append("Question: ").append(i.getQuestionText()).append("\n");
            sb.append("Answer: ").append(i.getUserAnswer()).append("\n");
            sb.append("Score: ").append(i.getScore()).append("\n\n");
        }

        String interactionText = sb.toString();

        // ✅ USE interactionText HERE
        String prompt = """
You are a senior technical interviewer.

Role: %s
Job Description: %s

Candidate performance score (0-100): %.2f

Interview interactions:
%s

Generate structured JSON response in this exact format:

{
  "overallScore": number,
  "strengths": ["point1", "point2"],
  "weakAreas": ["point1", "point2"],
  "improvementPlan": ["point1", "point2"],
  "readinessLevel": "Low | Moderate | Strong"
}

Respond ONLY with valid JSON.
No extra text.
No explanations.
No markdown.
""".formatted(
        role,
        jobDescription,
        finalScore,
        interactionText
);

            String response = callGroqAPI(prompt);

            // Extract JSON between first { and last }
            int start = response.indexOf("{");
            int end = response.lastIndexOf("}");

            if (start != -1 && end != -1) {
                response = response.substring(start, end + 1);
            }

            ObjectMapper mapper = new ObjectMapper();

            try {
                return mapper.readValue(response, FinalInterviewReport.class);
            } catch (Exception e) {
                throw new RuntimeException("Failed to parse final report. Raw response: " + response);
            }
    }
}
