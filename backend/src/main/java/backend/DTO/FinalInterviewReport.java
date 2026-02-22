package backend.DTO;
import java.util.List;

import lombok.Data;

@Data
public class FinalInterviewReport{
    private double overallScore;
    private List<String> strengths;
    private List<String> weakAreas;
    private List<String> improvementPlan;
    private String readinessLevel;
}

