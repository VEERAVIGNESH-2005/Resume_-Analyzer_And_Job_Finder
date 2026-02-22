package backend.DTO;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FitResultDTO {

    private double fitScore;
    private String decision;
    private List<String> matchedSkills;
    private List<String> missingSkills;
    private String explanation;
    private RecommendationsDTO recommendations;
}
