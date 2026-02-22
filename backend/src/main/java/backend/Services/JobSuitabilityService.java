package backend.Services;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class JobSuitabilityService {

    public String decide(
            boolean educationOk,
            boolean experienceOk,
            List<String> missingSkills,
            double semanticScore) {

        // 1️⃣ Hard eligibility
        if (!educationOk || !experienceOk) {
            return "Not Suitable";
        }

        // 2️⃣ Perfect match
        if (missingSkills.isEmpty()) {
            return "Suitable";
        }

        // 3️⃣ Partial match (skills gap is small)
        if (missingSkills.size() <= 2 && semanticScore >= 0.35) {
            return "Partially Suitable";
        }

        // 4️⃣ Otherwise
        return "Not Suitable";
    }
}
