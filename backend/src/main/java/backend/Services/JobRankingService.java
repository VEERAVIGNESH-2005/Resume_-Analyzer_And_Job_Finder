package backend.Services;

import org.springframework.stereotype.Service;

import backend.DTO.FormattedResumeDTO;
import backend.DTO.JobDTO;
import backend.DTO.RankedJobDTO;
import backend.DTO.SkillGapResultDTO;
import backend.Models.JobDocument;

@Service
public class JobRankingService {

    private final EducationEligibilityService educationService;
    private final ExperienceEligibilityService experienceService;
    private final RuleBasedSkillGapService ruleBasedSkillGapService;

    public JobRankingService(
            EducationEligibilityService educationService,
            ExperienceEligibilityService experienceService,
            RuleBasedSkillGapService ruleBasedSkillGapService) {

        this.educationService = educationService;
        this.experienceService = experienceService;
        this.ruleBasedSkillGapService = ruleBasedSkillGapService;
    }

    public RankedJobDTO rankJob(
            JobDTO job,
            FormattedResumeDTO resume,
            double semanticScore) {

        boolean educationEligible = educationService.isEligible(
                resume.getHighestEducationLevel(), job.getMinimumEducationLevel());

        boolean experienceEligible = experienceService.meetsRequirement(
                resume.getExperienceYears(), job.getMinimumExperienceYears());

        double educationScore = educationEligible ? 1.0 : 0.0;
        double experienceScore = experienceEligible ? 1.0 : 0.0;

        SkillGapResultDTO skillResult = ruleBasedSkillGapService.analyzeSkillGap(
                resume.getSkills(), resume.getProjects(), job.getRequiredSkills());

        double skillScore = skillResult.getSkillMatchScore();

        double finalScore = (0.5 * semanticScore) + (0.3 * skillScore) +
                (0.1 * experienceScore) + (0.1 * educationScore);

        RankedJobDTO dto = new RankedJobDTO();
        dto.setJobId(job.getJobId());
        dto.setJobTitle(job.getJobTitle());
        dto.setJobDescription(job.getJobDescription());
        dto.setJobType(job.getJobType());
        dto.setRequiredSkills(job.getRequiredSkills());
        dto.setMinimumEducationLevel(job.getMinimumEducationLevel());
        dto.setMinimumExperienceYears(job.getMinimumExperienceYears());
        dto.setSemanticScore(semanticScore);
        dto.setSkillMatchScore(skillScore);
        dto.setMatchingSkills(skillResult.getMatchedSkills());
        dto.setMissingSkills(skillResult.getMissingSkills());
        dto.setExperienceMatchScore(experienceScore);
        dto.setEducationMatchScore(educationScore);
        dto.setFinalScore(finalScore);

        return dto;
    }

    public RankedJobDTO rankJobFromMongo(
            JobDocument job,
            FormattedResumeDTO resume,
            double semanticScore) {

        boolean educationEligible = educationService.isEligible(
                resume.getHighestEducationLevel(), job.getMinimumEducationLevel());

        boolean experienceEligible = experienceService.meetsRequirement(
                resume.getExperienceYears(), job.getMinimumExperienceYears());

        double educationScore = educationEligible ? 1.0 : 0.0;
        double experienceScore = experienceEligible ? 1.0 : 0.0;

        SkillGapResultDTO skillResult = ruleBasedSkillGapService.analyzeSkillGap(
                resume.getSkills(), resume.getProjects(), job.getRequiredSkills());

        double skillScore = skillResult.getSkillMatchScore();

        double finalScore = (0.5 * semanticScore) + (0.3 * skillScore) +
                (0.1 * experienceScore) + (0.1 * educationScore);

        RankedJobDTO dto = new RankedJobDTO();
        dto.setJobId(job.getId());
        dto.setJobTitle(job.getJobTitle());
        dto.setJobDescription(job.getJobDescription());
        dto.setJobType(job.getJobType());
        dto.setRequiredSkills(job.getRequiredSkills());
        dto.setMinimumEducationLevel(job.getMinimumEducationLevel());
        dto.setMinimumExperienceYears(job.getMinimumExperienceYears());
        dto.setSemanticScore(semanticScore);
        dto.setSkillMatchScore(skillScore);
        dto.setMatchingSkills(skillResult.getMatchedSkills());
        dto.setMissingSkills(skillResult.getMissingSkills());
        dto.setExperienceMatchScore(experienceScore);
        dto.setEducationMatchScore(educationScore);
        dto.setFinalScore(finalScore);

        return dto;
    }
}
