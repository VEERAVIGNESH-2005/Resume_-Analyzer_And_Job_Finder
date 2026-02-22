package backend.DTO;

import lombok.Data;

@Data
public class StartInterviewRequest {

    private String userId;
    private String resumeSummary;
    private String role;
    private String jobDescription;
}
