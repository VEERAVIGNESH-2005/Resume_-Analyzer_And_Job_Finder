package backend.Services;

import org.springframework.stereotype.Service;

@Service
public class EducationEligibilityService {

    public boolean isEligible(
            String resumeEducationLevel,
            String jobMinimumLevel) {

        if ("Any".equalsIgnoreCase(jobMinimumLevel)) return true;
        if (resumeEducationLevel == null) return false;

        return resumeEducationLevel.equalsIgnoreCase(jobMinimumLevel)
                || resumeEducationLevel.equalsIgnoreCase("Master");
    }
}
