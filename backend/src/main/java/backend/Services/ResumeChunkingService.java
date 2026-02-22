package backend.Services;

import backend.DTO.FormattedResumeDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ResumeChunkingService {

    public List<String> createChunks(FormattedResumeDTO resume) {

        List<String> chunks = new ArrayList<>();

        // Summary
        if (resume.getSummary() != null && !resume.getSummary().isBlank()) {
            chunks.add("Summary: " + resume.getSummary());
        }

        // Skills
        if (resume.getSkills() != null && !resume.getSkills().isEmpty()) {
            chunks.add("Skills: " + String.join(", ", resume.getSkills()));
        }

        // Education (college + school already prefixed)
        if (resume.getEducation() != null && !resume.getEducation().isEmpty()) {
            for (String edu : resume.getEducation()) {
                chunks.add("Education: " + edu);
            }
        }

        // Projects (each project = one chunk)
        if (resume.getProjects() != null && !resume.getProjects().isEmpty()) {
            for (String project : resume.getProjects()) {
                chunks.add("Project: " + project);
            }
        }

        // Experience (only if present)
        if (resume.getExperience() != null && !resume.getExperience().isEmpty()) {
            for (String exp : resume.getExperience()) {
                chunks.add("Experience: " + exp);
            }
        }

        // Certifications
        if (resume.getCertifications() != null && !resume.getCertifications().isEmpty()) {
            chunks.add("Certifications: " + String.join(", ", resume.getCertifications()));
        }

        return chunks;
    }
}
