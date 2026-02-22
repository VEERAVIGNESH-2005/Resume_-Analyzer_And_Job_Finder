package backend.Services;

import backend.DTO.JobDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobChunkingService {

    public List<String> createChunks(JobDTO job) {

        List<String> chunks = new ArrayList<>();

        // Chunk 1: Job title + description
        chunks.add(
            "Job Title: " + job.getJobTitle() +
            ". Job Description: " + job.getJobDescription()
        );

        // Chunk 2: Required skills
        chunks.add(
            "Required Skills: " + String.join(", ", job.getRequiredSkills())
        );

        return chunks;
    }
}
