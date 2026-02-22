package backend.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import backend.Models.InterviewQuestion;
import backend.Repository.InterviewQuestionRepository;

@Service
public class InterviewQuestionEmbeddingMigration {

    private final InterviewQuestionRepository repository;
    private final EmbeddingService embeddingService;

    public InterviewQuestionEmbeddingMigration(
            InterviewQuestionRepository repository,
            EmbeddingService embeddingService) {
        this.repository = repository;
        this.embeddingService = embeddingService;
    }

    public void generateEmbeddingsForQuestions() {

        List<InterviewQuestion> questions = repository.findAll();

        for (InterviewQuestion q : questions) {

            if (q.getEmbedding() == null || q.getEmbedding().isEmpty()) {

                System.out.println("Generating embedding for: " 
                                    + q.getQuestionText());

                List<Double> embedding =
                        embeddingService.generateEmbedding(q.getQuestionText());

                q.setEmbedding(embedding);
                repository.save(q);

                System.out.println("Saved embedding size: " 
                                    + embedding.size());
            }
        }

        System.out.println("Embedding migration completed.");
    }
}