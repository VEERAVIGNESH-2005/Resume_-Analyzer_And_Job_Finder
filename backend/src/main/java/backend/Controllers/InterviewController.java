package backend.Controllers;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.DTO.FinalInterviewReport;
import backend.DTO.StartInterviewRequest;
import backend.Models.InterviewSession;
import backend.Services.InterviewService;

@RestController
@RequestMapping("/api/interview")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @PostMapping("/start")
    public InterviewSession startInterview(@RequestBody StartInterviewRequest request) {

        return interviewService.startInterview(
                request.getUserId(),
                request.getResumeSummary(),
                request.getRole(),
                request.getJobDescription()
        );
    }
        @GetMapping("/next/{sessionId}")
        public String getNext(@PathVariable String sessionId) {
            return interviewService.getCurrentQuestion(sessionId);
        }

        @PostMapping("/answer/{sessionId}")
        public String submitAnswer(
                @PathVariable String sessionId,
                @RequestBody Map<String, String> request) {

            return interviewService.submitAnswer(
                    sessionId,
                    request.get("answer")
            );
        }
        @GetMapping("/report/{sessionId}")
        public FinalInterviewReport GenerateReport(
            @PathVariable String sessionId){

            return interviewService.generateFinalReport(sessionId);
        }
}