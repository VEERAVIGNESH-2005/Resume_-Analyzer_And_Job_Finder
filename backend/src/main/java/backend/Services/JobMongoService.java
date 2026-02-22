package backend.Services;

import backend.DTO.JobCreateRequest;
import backend.Models.EmbeddingChunk;
import backend.Models.JobDocument;
import backend.Repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobMongoService {

    private final JobRepository jobRepository;
    private final EmbeddingService embeddingService;

    public JobMongoService(JobRepository jobRepository, EmbeddingService embeddingService) {
        this.jobRepository = jobRepository;
        this.embeddingService = embeddingService;
    }

    public JobDocument createJob(JobCreateRequest request) {
        List<String> chunks = createChunks(request);
        
        List<EmbeddingChunk> embeddingChunks = new ArrayList<>();
        for (String chunk : chunks) 
        {
            List<Double> vector = embeddingService.generateEmbedding(chunk);
            embeddingChunks.add(new EmbeddingChunk(chunk, vector));
        }

        JobDocument jobDocument = new JobDocument();
        jobDocument.setJobTitle(request.getJobTitle());
        jobDocument.setJobDescription(request.getJobDescription());
        jobDocument.setJobType(request.getJobType());
        jobDocument.setRequiredSkills(request.getRequiredSkills());
        jobDocument.setMinimumEducationLevel(request.getMinimumEducationLevel());
        jobDocument.setMinimumExperienceYears(request.getMinimumExperienceYears());
        jobDocument.setEmbeddingChunks(embeddingChunks);

        return jobRepository.save(jobDocument);
    }

    public List<JobDocument> getAllJobs() {
        return jobRepository.findAll();
    }

    public String migrateAllJobs(List<JobCreateRequest> jobs) {
        int success = 0;
        int failed = 0;
        
        for (JobCreateRequest job : jobs) {
            try {
                createJob(job);
                success++;
            } catch (Exception e) {
                failed++;
                System.err.println("Failed to migrate job: " + job.getJobTitle() + " - " + e.getMessage());
            }
        }
        
        return "Migration complete: " + success + " succeeded, " + failed + " failed";
    }

    private List<String> createChunks(JobCreateRequest request) {
        List<String> chunks = new ArrayList<>();
        chunks.add("Job Title: " + request.getJobTitle() + ". Job Description: " + request.getJobDescription());
        chunks.add("Required Skills: " + String.join(", ", request.getRequiredSkills()));
        return chunks;
    }
}
