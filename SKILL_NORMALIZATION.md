# Skill Normalization Service

## Purpose

Reduces skill matching errors by normalizing both resume skills and job role required skills to a common format.

## How It Works

### 1. Normalization Process

```
Input: "Spring Boot", "spring-boot", "SpringBoot"
    ↓
Lowercase: "spring boot", "spring-boot", "springboot"
    ↓
Remove special chars: "springboot", "springboot", "springboot"
    ↓
Map to synonym: "springboot", "springboot", "springboot"
    ↓
Output: "springboot" (all match!)
```

### 2. Synonym Mapping

Common variations are mapped to standard names:

| Variations | Normalized To |
|------------|---------------|
| JavaScript, JS | javascript |
| Node.js, Node, NodeJS | nodejs |
| Spring Boot, Spring, SpringBoot | springboot |
| React, ReactJS, React.js | react |
| PostgreSQL, Postgres | postgresql |
| MongoDB, Mongo | mongodb |
| Kubernetes, K8s | kubernetes |
| Machine Learning, ML | machinelearning |

## Example Matching

### Before Normalization ❌
```
Resume Skills: ["Spring Boot", "React.js", "Node.js"]
Job Required: ["SpringBoot", "React", "NodeJS"]
Matches: 0 (nothing matches!)
```

### After Normalization ✅
```
Resume Skills: ["Spring Boot", "React.js", "Node.js"]
    ↓ Normalized
["springboot", "react", "nodejs"]

Job Required: ["SpringBoot", "React", "NodeJS"]
    ↓ Normalized
["springboot", "react", "nodejs"]

Matches: 3 (all match!)
```

## Benefits

✅ **Reduces False Negatives** - "React" matches "React.js"  
✅ **Case Insensitive** - "JAVA" matches "java"  
✅ **Special Char Handling** - "C++" matches "C++"  
✅ **Synonym Support** - "K8s" matches "Kubernetes"  
✅ **Consistent Scoring** - Same skills always match  

## Adding New Synonyms

Edit `SkillNormalizationService.java`:

```java
static {
    // Add your custom mappings
    SKILL_SYNONYMS.put("nextjs", "nextjs");
    SKILL_SYNONYMS.put("next", "nextjs");
    
    SKILL_SYNONYMS.put("tailwind", "tailwindcss");
    SKILL_SYNONYMS.put("tailwindcss", "tailwindcss");
}
```

## Testing

### Test Case 1: Case Insensitive
```
Input: "JAVA", "Java", "java"
Output: All normalize to "java" ✅
```

### Test Case 2: Special Characters
```
Input: "Node.js", "Node-js", "NodeJS"
Output: All normalize to "nodejs" ✅
```

### Test Case 3: Synonyms
```
Input: "K8s", "Kubernetes"
Output: Both normalize to "kubernetes" ✅
```

## Integration

The normalization service is automatically used in:
- ✅ FitCheckService (skill matching)
- ✅ JobRankingService (can be added)
- ✅ Any skill comparison logic

## API Impact

No API changes needed! Normalization happens internally:

```
POST /api/fit-checker
- Resume has: ["React.js", "Node.js"]
- Job requires: ["React", "NodeJS"]
- Result: 100% match ✅
```

## Performance

- **Fast**: O(n) complexity
- **Memory**: ~100 synonym mappings
- **No external calls**: Pure Java logic

## Future Enhancements

1. Load synonyms from database
2. Machine learning-based similarity
3. Context-aware matching (e.g., "Java" language vs "Java" island)
4. Fuzzy matching for typos

## Done! 🎉

Your skill matching is now much more accurate!
