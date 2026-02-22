package backend.Services;

import backend.DTO.SkillGapResultDTO;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RuleBasedSkillGapService {

    // Skill normalization map for fuzzy matching
    private static final Map<String, Set<String>> SKILL_ALIASES = Map.ofEntries(
        Map.entry("react", Set.of("react", "react.js", "reactjs")),
        Map.entry("node", Set.of("node", "node.js", "nodejs")),
        Map.entry("javascript", Set.of("javascript", "js")),
        Map.entry("typescript", Set.of("typescript", "ts")),
        Map.entry("rest", Set.of("rest", "rest api", "rest apis", "restful", "restful api", "restful apis", "restful api design")),
        Map.entry("mongodb", Set.of("mongodb", "mongo")),
        Map.entry("postgresql", Set.of("postgresql", "postgres", "psql")),
        Map.entry("mysql", Set.of("mysql")),
        Map.entry("sql", Set.of("sql")),
        Map.entry("docker", Set.of("docker", "containerization")),
        Map.entry("kubernetes", Set.of("kubernetes", "k8s")),
        Map.entry("aws", Set.of("aws", "amazon web services")),
        Map.entry("python", Set.of("python", "py")),
        Map.entry("java", Set.of("java")),
        Map.entry("spring", Set.of("spring", "spring boot", "springboot")),
        Map.entry("git", Set.of("git", "github", "gitlab", "version control")),
        Map.entry("html", Set.of("html", "html5")),
        Map.entry("css", Set.of("css", "css3")),
        Map.entry("angular", Set.of("angular", "angularjs")),
        Map.entry("vue", Set.of("vue", "vue.js", "vuejs"))
    );

    public SkillGapResultDTO analyzeSkillGap(
            List<String> resumeSkills,
            List<String> resumeProjects,
            List<String> jobRequiredSkills) {

        // Normalize resume skills
        Set<String> normalizedResumeSkills = normalizeSkills(resumeSkills);
        
        // Extract skills from projects
        Set<String> projectSkills = extractSkillsFromProjects(resumeProjects);
        
        // Combine all resume evidence
        Set<String> allResumeSkills = new HashSet<>();
        allResumeSkills.addAll(normalizedResumeSkills);
        allResumeSkills.addAll(projectSkills);

        List<String> matchedSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();

        // Check each job required skill
        for (String jobSkill : jobRequiredSkills) {
            if (isSkillMatched(jobSkill, allResumeSkills)) {
                matchedSkills.add(jobSkill);
            } else {
                missingSkills.add(jobSkill);
            }
        }

        // Calculate score
        double skillMatchScore = jobRequiredSkills.isEmpty() ? 0.0 
            : (double) matchedSkills.size() / jobRequiredSkills.size();

        SkillGapResultDTO result = new SkillGapResultDTO();
        result.setMatchedSkills(matchedSkills);
        result.setMissingSkills(missingSkills);
        result.setSkillMatchScore(skillMatchScore);

        return result;
    }

    private Set<String> normalizeSkills(List<String> skills) {
        if (skills == null) return new HashSet<>();
        
        Set<String> normalized = new HashSet<>();
        for (String skill : skills) {
            if (skill != null) {
                normalized.add(skill.toLowerCase().trim());
            }
        }
        return normalized;
    }

    private Set<String> extractSkillsFromProjects(List<String> projects) {
        if (projects == null) return new HashSet<>();
        
        Set<String> extractedSkills = new HashSet<>();
        String projectText = String.join(" ", projects).toLowerCase();

        // Extract known skills from project descriptions
        for (Map.Entry<String, Set<String>> entry : SKILL_ALIASES.entrySet()) {
            for (String alias : entry.getValue()) {
                if (projectText.contains(alias)) {
                    extractedSkills.add(entry.getKey());
                    break;
                }
            }
        }

        return extractedSkills;
    }

    private boolean isSkillMatched(String jobSkill, Set<String> resumeSkills) {
        String normalizedJobSkill = jobSkill.toLowerCase().trim();

        // Direct match
        if (resumeSkills.contains(normalizedJobSkill)) {
            return true;
        }

        // Check aliases
        for (Map.Entry<String, Set<String>> entry : SKILL_ALIASES.entrySet()) {
            Set<String> aliases = entry.getValue();
            
            // If job skill matches any alias
            if (aliases.contains(normalizedJobSkill)) {
                // Check if resume has the canonical form
                if (resumeSkills.contains(entry.getKey())) {
                    return true;
                }
                // Check if resume has any alias
                for (String alias : aliases) {
                    if (resumeSkills.contains(alias)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}
