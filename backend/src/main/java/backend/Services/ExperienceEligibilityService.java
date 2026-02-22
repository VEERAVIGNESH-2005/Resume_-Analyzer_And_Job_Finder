package backend.Services;

import org.springframework.stereotype.Service;

@Service
public class ExperienceEligibilityService {

    public boolean meetsRequirement(
            int resumeExperience,
            int jobRequiredExperience) {

        return resumeExperience >= jobRequiredExperience;
    }
}