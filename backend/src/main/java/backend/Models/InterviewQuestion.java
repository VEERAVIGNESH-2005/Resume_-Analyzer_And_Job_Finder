package backend.Models;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document(collection = "interview_questions")
@Data
public class InterviewQuestion {
    @Id
    private String id;

    private String role;
    private String category;
    private String difficulty;
    private List<String> skills;

    private String questionText;

    private List<Double> embedding;  // ADD THIS
}
