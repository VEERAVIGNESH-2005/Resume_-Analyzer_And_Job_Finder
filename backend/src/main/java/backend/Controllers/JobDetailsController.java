package backend.Controllers;

import backend.DTO.RankedJobDTO;
import backend.Services.JobDetailsGenerationService;
import backend.Services.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/job-details")
public class JobDetailsController {

    private final JobDetailsGenerationService jobDetailsGenerationService;
    private final JobService jobService;

    public JobDetailsController(
            JobDetailsGenerationService jobDetailsGenerationService,
            JobService jobService) {
        this.jobDetailsGenerationService = jobDetailsGenerationService;
        this.jobService = jobService;
    }

    @PostMapping
    public ResponseEntity<?> getJobDetails(@RequestBody RankedJobDTO rankedJob) {
        
        // Generate detailed explanation using LLM
        String detailedExplanation = jobDetailsGenerationService.generateJobDetails(rankedJob);

        return ResponseEntity.ok(
            Map.of(
                "jobId", rankedJob.getJobId(),
                "jobTitle", rankedJob.getJobTitle(),
                "detailedExplanation", detailedExplanation,
                "matchScore", rankedJob.getFinalScore(),
                "matchedSkills", rankedJob.getMatchingSkills(),
                "missingSkills", rankedJob.getMissingSkills(),
                "jobDescription", rankedJob.getJobDescription(),
                "requiredSkills", rankedJob.getRequiredSkills(),
                "minimumExperience", rankedJob.getMinimumExperienceYears(),
                "minimumEducation", rankedJob.getMinimumEducationLevel()
            )
        );
    }
}
