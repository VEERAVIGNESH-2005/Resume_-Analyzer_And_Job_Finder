package backend.Models;

import java.util.List;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "job_roles")
public class JobRole {
    @Id
    private String id;
    private String roleName;
    private String category;
    private List<String> requiredSkills;
    private List<String> optionalSkills;
    private Map<String, Integer> skillWeightage;
    private String minimumEducation;
    private int minimumExperienceYears;
}
