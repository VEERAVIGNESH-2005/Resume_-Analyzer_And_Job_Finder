package backend.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationsDTO {
    private List<CourseRecommendation> courses;
    private List<ProjectRecommendation> projects;
    private List<CertificationRecommendation> certifications;
    private LearningPathDTO learningPath;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CourseRecommendation {
        private String title;
        private String platform;
        private String url;
        private String duration;
        private String description;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProjectRecommendation {
        private String title;
        private String description;
        private List<String> technologies;
        private String whyThisHelps;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CertificationRecommendation {
        private String name;
        private String provider;
        private String level;
        private String url;
        private String description;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LearningPathDTO {
        private List<String> steps;
        private String estimatedTime;
    }
}
