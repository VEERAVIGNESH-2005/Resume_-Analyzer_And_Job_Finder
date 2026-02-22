package backend.Services;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SkillNormalizationService {

    private static final Map<String, String> SKILL_SYNONYMS = new HashMap<>();
    
    static {
        // Programming Languages
        SKILL_SYNONYMS.put("javascript", "javascript");
        SKILL_SYNONYMS.put("js", "javascript");
        SKILL_SYNONYMS.put("nodejs", "nodejs");
        SKILL_SYNONYMS.put("node", "nodejs");
        SKILL_SYNONYMS.put("typescript", "typescript");
        SKILL_SYNONYMS.put("ts", "typescript");
        
        // Java Ecosystem
        SKILL_SYNONYMS.put("java", "java");
        SKILL_SYNONYMS.put("springboot", "springboot");
        SKILL_SYNONYMS.put("spring", "springboot");
        SKILL_SYNONYMS.put("hibernate", "hibernate");
        
        // Frontend
        SKILL_SYNONYMS.put("react", "react");
        SKILL_SYNONYMS.put("reactjs", "react");
        SKILL_SYNONYMS.put("angular", "angular");
        SKILL_SYNONYMS.put("vue", "vue");
        SKILL_SYNONYMS.put("vuejs", "vue");
        
        // Databases
        SKILL_SYNONYMS.put("mysql", "mysql");
        SKILL_SYNONYMS.put("postgresql", "postgresql");
        SKILL_SYNONYMS.put("postgres", "postgresql");
        SKILL_SYNONYMS.put("mongodb", "mongodb");
        SKILL_SYNONYMS.put("mongo", "mongodb");
        SKILL_SYNONYMS.put("sql", "sql");
        SKILL_SYNONYMS.put("oracle", "oracle");
        SKILL_SYNONYMS.put("mssql", "mssql");
        SKILL_SYNONYMS.put("db", "sql");
        SKILL_SYNONYMS.put("mysql" , "sql");
        SKILL_SYNONYMS.put("postgresql" , "sql");
        SKILL_SYNONYMS.put("postgres" , "sql");
        
        // Cloud & DevOps
        SKILL_SYNONYMS.put("aws", "aws");
        SKILL_SYNONYMS.put("amazon", "aws");
        SKILL_SYNONYMS.put("docker", "docker");
        SKILL_SYNONYMS.put("kubernetes", "kubernetes");
        SKILL_SYNONYMS.put("k8s", "kubernetes");
        SKILL_SYNONYMS.put("jenkins", "jenkins");
        SKILL_SYNONYMS.put("git", "git");
        SKILL_SYNONYMS.put("github", "git");
        
        // Python Ecosystem
        SKILL_SYNONYMS.put("python", "python");
        SKILL_SYNONYMS.put("django", "django");
        SKILL_SYNONYMS.put("flask", "flask");
        SKILL_SYNONYMS.put("pandas", "pandas");
        SKILL_SYNONYMS.put("numpy", "numpy");
        
        // Others
        SKILL_SYNONYMS.put("restapis", "restapi");
        SKILL_SYNONYMS.put("rest", "restapi");
        SKILL_SYNONYMS.put("api", "restapi");
        SKILL_SYNONYMS.put("microservices", "microservices");
        SKILL_SYNONYMS.put("microservice", "microservices");
        SKILL_SYNONYMS.put("machinelearning", "machinelearning");
        SKILL_SYNONYMS.put("ml", "machinelearning");
        SKILL_SYNONYMS.put("ai", "ai");
        SKILL_SYNONYMS.put("redis", "redis");
        SKILL_SYNONYMS.put("kafka", "kafka");
    }

    public String normalizeSkill(String skill) {
        if (skill == null || skill.trim().isEmpty()) {
            return "";
        }
        
        // Step 1: Convert to lowercase and remove special characters
        String normalized = skill.toLowerCase()
                .replaceAll("[^a-z0-9]", "")
                .trim();
        
        // Step 2: Map to standard synonym
        return SKILL_SYNONYMS.getOrDefault(normalized, normalized);
    }

    public Set<String> normalizeSkills(List<String> skills) {
        if (skills == null) {
            return new HashSet<>();
        }
        
        return skills.stream()
                .map(this::normalizeSkill)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toSet());
    }

    public Map<String, String> createSkillMapping(List<String> originalSkills) {
        Map<String, String> mapping = new HashMap<>();
        
        for (String skill : originalSkills) {
            String normalized = normalizeSkill(skill);
            mapping.put(normalized, skill);
        }
        
        return mapping;
    }
}
