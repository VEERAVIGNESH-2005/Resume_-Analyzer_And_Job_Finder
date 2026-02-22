package backend.Services;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import backend.DTO.FinalInterviewReport;
import backend.Models.Interaction;
import backend.Models.InterviewQuestion;
import backend.Models.InterviewSession;
import backend.Repository.InterviewQuestionRepository;
import backend.Repository.InterviewSessionRepository;

@Service
public class InterviewService {

    private final InterviewRetrievalService retrievalService;
    private final InterviewSessionRepository sessionRepository;
    private final InterviewQuestionRepository interviewQuestionRepository;
    private final InterviewLLMService llmService;

    public InterviewService(
            InterviewRetrievalService retrievalService,
            InterviewSessionRepository sessionRepository,
            InterviewQuestionRepository interviewQuestionRepository,
            InterviewLLMService llmService) {
        this.retrievalService = retrievalService;
        this.sessionRepository = sessionRepository;
        this.interviewQuestionRepository = interviewQuestionRepository;
        this.llmService = llmService;
    }

    public InterviewSession startInterview(
            String userId,
            String resumeSummary,
            String role,
            String jobDescription
    ) {

        List<InterviewQuestion> questions =
                retrievalService.retrieveTopQuestions(resumeSummary, jobDescription);

        InterviewSession session = new InterviewSession();
        session.setUserId(userId);
        session.setRole(role);
        session.setJobDescription(jobDescription);

        List<InterviewQuestion> topQuestions =
                questions.stream()
                        .limit(20)
                        .collect(Collectors.toList());

        Collections.shuffle(topQuestions);

        List<String> selectedIds =
                topQuestions.stream()
                        .limit(10)
                        .map(InterviewQuestion::getId)
                        .toList();

        session.setBaseQuestionIds(selectedIds);

        session.setCurrentIndex(0);
        session.setInteractions(new ArrayList<>());
        session.setStatus("ONGOING");

        return sessionRepository.save(session);
    }

    public String getCurrentQuestion(String sessionId) {

        InterviewSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        if (session.getStatus().equals("COMPLETED")) {
            return "INTERVIEW_COMPLETED";
        }

        if (session.getCurrentIndex() >= 10) {
            session.setStatus("COMPLETED");
            sessionRepository.save(session);
            return "INTERVIEW_COMPLETED";
        }

        String questionId = session.getBaseQuestionIds()
                .get(session.getCurrentIndex());

        InterviewQuestion question = interviewQuestionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        return question.getQuestionText();
    }

    public String submitAnswer(String sessionId, String answer) {

        InterviewSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        String questionId = session.getBaseQuestionIds()
                .get(session.getCurrentIndex());

        InterviewQuestion question = interviewQuestionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        InterviewLLMService.EvaluationResult result =
                llmService.evaluateAnswer(question.getQuestionText(), answer);

        Interaction interaction = new Interaction();
        interaction.setQuestionText(question.getQuestionText());
        interaction.setUserAnswer(answer);
        interaction.setScore(result.getScore());
        interaction.setFeedback(result.getFeedback());
        interaction.setFollowUp(false);

        session.getInteractions().add(interaction);

        // Follow-up logic
                if (result.getScore() < 5 && !session.isFollowUpAsked()) 
        {
                String followUp =
                        llmService.generateFollowUp(question.getQuestionText());

                interaction.setFollowUp(true);

                session.setFollowUpAsked(true);   // mark follow-up used
                sessionRepository.save(session);

                return followUp;
        }

        // Reset follow-up flag for next base question
        session.setFollowUpAsked(false);

        // Move to next base question
        session.setCurrentIndex(session.getCurrentIndex() + 1);
        sessionRepository.save(session);

        return getCurrentQuestion(sessionId);
    }   
        public FinalInterviewReport generateFinalReport(String sessionId) {

                InterviewSession session =
                        sessionRepository.findById(sessionId)
                                .orElseThrow(() ->
                                        new RuntimeException("Session not found"));

                if (!session.getStatus().equals("COMPLETED")) {
                        throw new RuntimeException("Interview not completed yet");
                }

                return llmService.generateFinalReport(
                        session.getInteractions(),
                        session.getRole(),
                        session.getJobDescription()
                );
        }
}