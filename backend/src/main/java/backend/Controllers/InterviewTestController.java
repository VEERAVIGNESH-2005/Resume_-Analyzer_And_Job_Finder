package backend.Controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.Services.InterviewRetrievalService;

@RestController
@RequestMapping("/api/test-interview")
public class InterviewTestController {

    private final InterviewRetrievalService retrievalService;

    public InterviewTestController(
            InterviewRetrievalService retrievalService) {
        this.retrievalService = retrievalService;
    }

    @GetMapping("/retrieve")
    public List<String> testRetrieve() {

        String resume =
                "I have experience in Spring Boot, REST APIs, MySQL and JWT authentication.";

        String jobDesc =
                "Looking for Backend Developer skilled in REST API design, Spring Boot, and database systems.";

        return retrievalService
                .retrieveTopQuestions(resume, jobDesc)
                .stream()
                .map(q -> q.getQuestionText())
                .toList();
    }
}
