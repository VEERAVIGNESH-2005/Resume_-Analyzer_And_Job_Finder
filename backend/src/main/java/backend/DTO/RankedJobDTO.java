package backend.DTO;

import java.util.List;

public class RankedJobDTO {

    // 🔹 Job Details (from DB)
    private String jobId;
    private String jobTitle;
    private String jobDescription;
    private String jobType;

    private List<String> requiredSkills;
    private int minimumExperienceYears;
    private String minimumEducationLevel;

    // 🔹 Ranking & Analysis
    private double semanticScore;
    private double skillMatchScore;
    private double experienceMatchScore;
    private double educationMatchScore;

    private List<String> matchingSkills;
    private List<String> missingSkills;

    private double finalScore;

    // getters & setters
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

    public String getJobType() {
        return jobType;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public List<String> getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(List<String> requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public int getMinimumExperienceYears() {
        return minimumExperienceYears;
    }

    public void setMinimumExperienceYears(int minimumExperienceYears) {
        this.minimumExperienceYears = minimumExperienceYears;
    }

    public String getMinimumEducationLevel() {
        return minimumEducationLevel;
    }

    public void setMinimumEducationLevel(String minimumEducationLevel) {
        this.minimumEducationLevel = minimumEducationLevel;
    }

    public double getSemanticScore() {
        return semanticScore;
    }

    public void setSemanticScore(double semanticScore) {
        this.semanticScore = semanticScore;
    }

    public double getSkillMatchScore() {
        return skillMatchScore;
    }

    public void setSkillMatchScore(double skillMatchScore) {
        this.skillMatchScore = skillMatchScore;
    }

    public double getExperienceMatchScore() {
        return experienceMatchScore;
    }

    public void setExperienceMatchScore(double experienceMatchScore) {
        this.experienceMatchScore = experienceMatchScore;
    }

    public double getEducationMatchScore() {
        return educationMatchScore;
    }

    public void setEducationMatchScore(double educationMatchScore) {
        this.educationMatchScore = educationMatchScore;
    }

    public List<String> getMatchingSkills() {
        return matchingSkills;
    }

    public void setMatchingSkills(List<String> matchingSkills) {
        this.matchingSkills = matchingSkills;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }

    public double getFinalScore() {
        return finalScore;
    }

    public void setFinalScore(double finalScore) {
        this.finalScore = finalScore;
    }
}
