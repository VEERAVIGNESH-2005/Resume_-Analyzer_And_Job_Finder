package backend.Services;

import backend.DTO.FormattedResumeDTO;
import backend.DTO.RecommendationsDTO;
import backend.DTO.FitResultDTO;
import backend.Models.JobRole;
import backend.Repository.JobRoleRepository;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class FitCheckService {

    private final JobRoleRepository jobRoleRepository;
    private final SkillNormalizationService skillNormalizationService;
    private final LLMRecommendationService llmRecommendationService;

    public FitCheckService(JobRoleRepository jobRoleRepository, 
                          SkillNormalizationService skillNormalizationService,
                          LLMRecommendationService llmRecommendationService) {
        this.jobRoleRepository = jobRoleRepository;
        this.skillNormalizationService = skillNormalizationService;
        this.llmRecommendationService = llmRecommendationService;
    }

    public FitResultDTO checkFit(FormattedResumeDTO resumeDTO, String roleName) {

        // 1. Fetch Job Role from DB
        JobRole role = jobRoleRepository.findByRoleName(roleName)
                .orElseThrow(() -> new RuntimeException("Role '" + roleName + "' not found in database"));

        // 2. Normalize resume skills
        Set<String> normalizedResumeSkills = skillNormalizationService.normalizeSkills(resumeDTO.getSkills());

        // 3. Match skills with weightage
        List<String> matchedSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();

        int totalWeight = 0;
        int matchedWeight = 0;

        for (String requiredSkill : role.getRequiredSkills()) {
            String normalizedRequired = skillNormalizationService.normalizeSkill(requiredSkill);
            int weight = role.getSkillWeightage() != null ? 
                    role.getSkillWeightage().getOrDefault(requiredSkill, 1) : 1;

            totalWeight += weight;

            if (normalizedResumeSkills.contains(normalizedRequired)) {
                matchedSkills.add(requiredSkill);
                matchedWeight += weight;
            } else {
                missingSkills.add(requiredSkill);
            }
        }

        // 4. Calculate fit score
        double fitScore = totalWeight == 0 ? 0 : (matchedWeight * 100.0) / totalWeight;

        // 5. Determine decision
        String decision = getDecision(fitScore);

        // 6. Generate explanation
        String explanation = generateExplanation(roleName, fitScore, matchedSkills.size(), 
                role.getRequiredSkills().size(), missingSkills);

        // 7. Generate LLM recommendations
        RecommendationsDTO recommendations = llmRecommendationService.generateRecommendations(
                roleName, matchedSkills, missingSkills, fitScore);

        FitResultDTO result = new FitResultDTO();
        result.setFitScore(Math.round(fitScore * 100.0) / 100.0);
        result.setDecision(decision);
        result.setMatchedSkills(matchedSkills);
        result.setMissingSkills(missingSkills);
        result.setExplanation(explanation);
        result.setRecommendations(recommendations);

        return result;
    }

    private String getDecision(double score) {
        if (score >= 75) return "Strong Fit";
        if (score >= 50) return "Moderate Fit";
        if (score >= 25) return "Weak Fit";
        return "Not Suitable";
    }

    private String generateExplanation(String role, double score, int matched, 
            int total, List<String> missingSkills) {
        
        StringBuilder explanation = new StringBuilder();
        explanation.append("For the role of '").append(role).append("', ");
        explanation.append("you matched ").append(matched).append(" out of ")
                .append(total).append(" required skills (").append(String.format("%.1f", score))
                .append("%). ");
        
        if (score >= 75) {
            explanation.append("Excellent match! You have most of the required skills.");
        } else if (score >= 50) {
            explanation.append("Good match, but consider improving: ")
                    .append(String.join(", ", missingSkills.subList(0, Math.min(3, missingSkills.size()))));
        } else {
            explanation.append("Consider learning these key skills: ")
                    .append(String.join(", ", missingSkills.subList(0, Math.min(5, missingSkills.size()))));
        }
        
        return explanation.toString();
    }
}
