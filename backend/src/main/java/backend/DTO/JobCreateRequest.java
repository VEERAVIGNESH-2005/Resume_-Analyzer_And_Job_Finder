package backend.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobCreateRequest {
    private String jobTitle;
    private String jobDescription;
    private String jobType;
    private List<String> requiredSkills;
    private String minimumEducationLevel;
    private Integer minimumExperienceYears;
}
