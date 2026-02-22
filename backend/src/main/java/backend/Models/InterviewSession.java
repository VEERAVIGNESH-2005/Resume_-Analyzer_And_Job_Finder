package backend.Models;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document(collection = "interview_sessions")
@Data
public class InterviewSession {

    @Id
    private String id;

    private String userId;
    private String role;
    private String jobDescription;

    private List<String> baseQuestionIds;

    private int currentIndex;

    private List<Interaction> interactions;
    
    private boolean followUpAsked;

    private String status; // ONGOING / COMPLETED
}