package backend.DTO;

import java.util.List;

public class JobDTO {

    private String jobId;
    private String jobTitle;
    private String jobDescription;

    // Skill requirements
    private List<String> requiredSkills;

    // Job classification
    private String jobType; // Backend / Frontend / Full Stack

    // Education requirements
    private String minimumEducationLevel; // Bachelor / Master / Any
    private List<String> preferredFieldsOfStudy; // CS, IT, etc.

    // Experience requirement (SAFE)
    private Integer minimumExperienceYears; // 0 for entry-level

    // Getters & setters
    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getJobDescription() {
        return jobDescription;
    }

    public void setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
    }

    public List<String> getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(List<String> requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public String getJobType() {
        return jobType;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public String getMinimumEducationLevel() {
        return minimumEducationLevel;
    }

    public void setMinimumEducationLevel(String minimumEducationLevel) {
        this.minimumEducationLevel = minimumEducationLevel;
    }

    public List<String> getPreferredFieldsOfStudy() {
        return preferredFieldsOfStudy;
    }

    public void setPreferredFieldsOfStudy(List<String> preferredFieldsOfStudy) {
        this.preferredFieldsOfStudy = preferredFieldsOfStudy;
    }

    public Integer getMinimumExperienceYears() {
        return minimumExperienceYears;
    }

    public void setMinimumExperienceYears(Integer minimumExperienceYears) {
        this.minimumExperienceYears = minimumExperienceYears;
    }
}
