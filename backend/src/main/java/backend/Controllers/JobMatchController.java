package backend.Controllers;

import backend.DTO.FormattedResumeDTO;
import backend.DTO.RankedJobDTO;
import backend.Models.JobDocument;
import backend.Services.*;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/match")
public class JobMatchController {

    private final ResumeParseService resumeParseService;
    private final TextCleaningService textCleaningService;
    private final ResumeFormattingService resumeFormattingService;
    private final JobMongoSemanticSearchService jobMongoSemanticSearchService;
    private final JobRankingService jobRankingService;

    public JobMatchController(
            ResumeParseService resumeParseService,
            TextCleaningService textCleaningService,
            ResumeFormattingService resumeFormattingService,
            JobMongoSemanticSearchService jobMongoSemanticSearchService,
            JobRankingService jobRankingService) {

        this.resumeParseService = resumeParseService;
        this.textCleaningService = textCleaningService;
        this.resumeFormattingService = resumeFormattingService;
        this.jobMongoSemanticSearchService = jobMongoSemanticSearchService;
        this.jobRankingService = jobRankingService;
    }

    @PostMapping
    public ResponseEntity<?> matchResumeWithJob(
            @RequestParam("file") MultipartFile resumeFile) {

        String rawText = resumeParseService.extractText(resumeFile);
        String cleanedText = textCleaningService.cleanText(rawText);
        FormattedResumeDTO resume = resumeFormattingService.formatResumeWithLLM(cleanedText);

        String resumeQuery = "Skills: " + String.join(", ", resume.getSkills()) +
                ". Projects: " + String.join(", ", resume.getProjects());

        List<JobMongoSemanticSearchService.JobWithScore> topJobs = 
                jobMongoSemanticSearchService.searchTopKJobs(resumeQuery, 50);

        Map<String, RankedJobDTO> uniqueJobs = new HashMap<>();

        for (JobMongoSemanticSearchService.JobWithScore jobWithScore : topJobs) {
            JobDocument jobDoc = jobWithScore.getJob();
            
            RankedJobDTO ranked = jobRankingService.rankJobFromMongo(
                    jobDoc, resume, jobWithScore.getScore());

            String jobId = jobDoc.getId();

            if (!uniqueJobs.containsKey(jobId)) {
                uniqueJobs.put(jobId, ranked);
            } else {
                RankedJobDTO existing = uniqueJobs.get(jobId);
                if (ranked.getFinalScore() > existing.getFinalScore()) {
                    uniqueJobs.put(jobId, ranked);
                }
            }

            if (uniqueJobs.size() >= 10) {
                break;
            }
        }

        List<RankedJobDTO> rankedJobs = new ArrayList<>(uniqueJobs.values());
        rankedJobs.sort((a, b) -> Double.compare(b.getFinalScore(), a.getFinalScore()));

        if (rankedJobs.size() > 10) {
            rankedJobs = rankedJobs.subList(0, 10);
        }

        return ResponseEntity.ok(Map.of("recommendedJobs", rankedJobs));
    }
}
