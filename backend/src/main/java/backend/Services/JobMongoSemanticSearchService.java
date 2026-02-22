package backend.Services;

import backend.Models.EmbeddingChunk;
import backend.Models.JobDocument;
import backend.Repository.JobRepository;
import backend.Utils.CosineSimilarityUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class JobMongoSemanticSearchService {

    private final JobRepository jobRepository;
    private final EmbeddingService embeddingService;

    public JobMongoSemanticSearchService(JobRepository jobRepository, EmbeddingService embeddingService) {
        this.jobRepository = jobRepository;
        this.embeddingService = embeddingService;
    }

    public List<JobWithScore> searchTopKJobs(String query, int topK) {
        List<Double> queryEmbedding = embeddingService.generateEmbedding(query);
        List<JobDocument> allJobs = jobRepository.findAll();
        
        List<JobWithScore> results = new ArrayList<>();
        
        for (JobDocument job : allJobs) {
            double maxScore = 0.0;
            
            for (EmbeddingChunk chunk : job.getEmbeddingChunks()) {
                double similarity = CosineSimilarityUtil.calculate(queryEmbedding, chunk.getVector());
                maxScore = Math.max(maxScore, similarity);
            }
            
            results.add(new JobWithScore(job, maxScore));
        }
        
        results.sort(Comparator.comparingDouble(JobWithScore::getScore).reversed());
        
        return results.stream().limit(topK).toList();
    }

    public static class JobWithScore {
        private final JobDocument job;
        private final double score;

        public JobWithScore(JobDocument job, double score) {
            this.job = job;
            this.score = score;
        }

        public JobDocument getJob() {
            return job;
        }

        public double getScore() {
            return score;
        }
    }
}
