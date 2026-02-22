package backend.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import backend.Models.InterviewQuestion;
import backend.Repository.InterviewQuestionRepository;
import backend.Utils.CosineSimilarityUtil;

@Service
public class InterviewRetrievalService {

    private final InterviewQuestionRepository repository;
    private final EmbeddingService embeddingService;

    public InterviewRetrievalService(
            InterviewQuestionRepository repository,
            EmbeddingService embeddingService) {
        this.repository = repository;
        this.embeddingService = embeddingService;
    }

    public List<InterviewQuestion> retrieveTopQuestions(
            String resumeSummary,
            String jobDescription
    ) {

        // 1️⃣ Combine context
        String combinedContext = resumeSummary + " " + jobDescription;

        // 2️⃣ Generate embedding for query
        List<Double> queryEmbedding =
                embeddingService.generateEmbedding(combinedContext);

        // 3️⃣ Fetch all stored questions
        List<InterviewQuestion> allQuestions =
                repository.findAll();

        // 4️⃣ Sort by cosine similarity
        return allQuestions.stream()
                .sorted((q1, q2) -> Double.compare(
                        cosine(queryEmbedding, q2.getEmbedding()),
                        cosine(queryEmbedding, q1.getEmbedding())
                ))
                .limit(15)
                .toList();
    }

    private double cosine(List<Double> a, List<Double> b) {
        return CosineSimilarityUtil.calculate(a, b);
    }
}