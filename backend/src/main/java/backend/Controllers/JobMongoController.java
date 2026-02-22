package backend.Controllers;

import backend.DTO.JobCreateRequest;
import backend.Models.JobDocument;
import backend.Services.JobMongoService;
import backend.Services.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/mongo/jobs")
public class JobMongoController {

    private final JobMongoService jobMongoService;
    private final JobService jobService;

    public JobMongoController(JobMongoService jobMongoService, JobService jobService) {
        this.jobMongoService = jobMongoService;
        this.jobService = jobService;
    }

    @PostMapping
    public ResponseEntity<JobDocument> createJob(@RequestBody JobCreateRequest request) {
        JobDocument created = jobMongoService.createJob(request);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<JobDocument>> getAllJobs() {
        return ResponseEntity.ok(jobMongoService.getAllJobs());
    }

    @PostMapping("/migrate")
    public ResponseEntity<String> migrateAllJobs() {
        List<JobCreateRequest> jobs = jobService.getAllJobs().stream()
            .map(job -> new JobCreateRequest(
                job.getJobTitle(),
                job.getJobDescription(),
                job.getJobType(),
                job.getRequiredSkills(),
                job.getMinimumEducationLevel(),
                job.getMinimumExperienceYears()
            ))
            .collect(Collectors.toList());
        
        String result = jobMongoService.migrateAllJobs(jobs);
        return ResponseEntity.ok(result);
    }
}
