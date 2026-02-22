package backend.Models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "jobs")
public class JobDocument {
    @Id
    private String id;
    private String jobTitle;
    private String jobDescription;
    private String jobType;
    private List<String> requiredSkills;
    private String minimumEducationLevel;
    private Integer minimumExperienceYears;
    private List<EmbeddingChunk> embeddingChunks;
}
