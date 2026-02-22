package backend.Services;
import java.io.InputStream;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import backend.DTO.JobDTO;
import jakarta.annotation.PostConstruct;

@Service
public class JobService {

    private List<JobDTO> jobs;

    @PostConstruct
    public void loadJobs() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("Job/Jobdb.json");

            jobs = mapper.readValue(is, new TypeReference<List<JobDTO>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to load jobs", e);
        }
    }

    public JobDTO getJobByTitle(String title) {
        return jobs.stream()
            .filter(j -> j.getJobTitle().equalsIgnoreCase(title))
            .findFirst()
            .orElse(null);
    }

    public List<JobDTO> getAllJobs() {
        return jobs;
    }
}
