package backend.Controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import backend.DTO.FitResultDTO;
import backend.DTO.FormattedResumeDTO;
import backend.Services.FitCheckService;
import backend.Services.ResumeFormattingService;
import backend.Services.ResumeParseService;
import backend.Services.TextCleaningService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api")
public class FitcheckController {

    private final ResumeParseService resumeParseService;
    private final TextCleaningService textCleaningService;
    private final ResumeFormattingService resumeFormattingService;
    private final FitCheckService fitCheckService;

    public FitcheckController(ResumeParseService resumeParseService,
                              TextCleaningService textCleaningService,
                              ResumeFormattingService resumeFormattingService,
                              FitCheckService fitCheckService) {
        this.resumeParseService = resumeParseService;
        this.textCleaningService = textCleaningService;
        this.resumeFormattingService = resumeFormattingService;
        this.fitCheckService = fitCheckService;
    }

    @PostMapping("/fit-checker")
    public ResponseEntity<?> fitChecker(
            @RequestParam("file") MultipartFile resumeFile,
            @RequestParam("role") String roleName) {

        try {
            // 1. Parse resume
            String rawResumeText = resumeParseService.extractText(resumeFile);
            
            // 2. Clean text
            String cleanedResumeText = textCleaningService.cleanText(rawResumeText);
            
            // 3. Format with LLM
            FormattedResumeDTO resume = resumeFormattingService.formatResumeWithLLM(cleanedResumeText);
            
            // 4. Check fit against role
            FitResultDTO result = fitCheckService.checkFit(resume, roleName);

            return ResponseEntity.ok(result);
            
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error processing resume: " + e.getMessage());
        }
    }
}
