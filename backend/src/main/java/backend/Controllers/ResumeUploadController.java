package backend.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import backend.DTO.FormattedResumeDTO;
import backend.Services.*;

@RestController
@RequestMapping("/api/resume")
public class ResumeUploadController {

    private final TextCleaningService textCleaningService;
    private final ResumeParseService resumeParseService;
    private final ResumeFormattingService resumeFormattingService;

    public ResumeUploadController(
            TextCleaningService textCleaningService,
            ResumeParseService resumeParseService,
            ResumeFormattingService resumeFormattingService) {
        this.textCleaningService = textCleaningService;
        this.resumeParseService = resumeParseService;
        this.resumeFormattingService = resumeFormattingService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadResume(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("Uploaded file is empty");
            }

            String fileName = file.getOriginalFilename();
            if (fileName == null || (!fileName.endsWith(".pdf") && !fileName.endsWith(".docx"))) {
                return ResponseEntity.badRequest().body("Only PDF or DOCX files are allowed");
            }

            String extractedText = resumeParseService.extractText(file);
            String cleanText = textCleaningService.cleanText(extractedText);
            FormattedResumeDTO formattedJson = resumeFormattingService.formatResumeWithLLM(cleanText);

            return ResponseEntity.ok(formattedJson);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
