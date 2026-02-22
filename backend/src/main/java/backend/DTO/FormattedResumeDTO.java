package backend.DTO;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class FormattedResumeDTO {

    // Single-value fields
    private String name;
    private String email;
    private String phone;
    private String location;
    private String summary;
    private String githubLink;
    private String linkedInLink;
    private String leetcodeLink;

    // Multi-value fields
    private List<String> skills;
    private List<String> education;
    private List<String> experience;
    private List<String> projects;
    private List<String> certifications;
    private List<String> languages;

    // Getters & Setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getGithubLink() {
        return githubLink;
    }

    public void setGithubLink(String githubLink) {
        this.githubLink = githubLink;
    }

    public String getLinkedInLink() {
        return linkedInLink;
    }

    public void setLinkedInLink(String linkedInLink) {
        this.linkedInLink = linkedInLink;
    }

    public String getLeetcodeLink() {
        return leetcodeLink;
    }

    public void setLeetcodeLink(String leetcodeLink) {
        this.leetcodeLink = leetcodeLink;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public List<String> getEducation() {
        return education;
    }

    public void setEducation(List<String> education) {
        this.education = education;
    }

    public List<String> getExperience() {
        return experience;
    }

    public void setExperience(List<String> experience) {
        this.experience = experience;
    }

    public List<String> getProjects() {
        return projects;
    }

    public void setProjects(List<String> projects) {
        this.projects = projects;
    }

    public List<String> getCertifications() {
        return certifications;
    }

    public void setCertifications(List<String> certifications) {
        this.certifications = certifications;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    public String getHighestEducationLevel()
    {
        if (education == null) return null;

        for (String edu : education) {
            String lower = edu.toLowerCase();
            if (lower.contains("master")) return "Master";
            if (lower.contains("b.e") || lower.contains("b.tech") || lower.contains("bachelor"))
                return "Bachelor";
        }
        return null;
    }

    public int getExperienceYears() 
    {
        if (experience == null) return 0;

        for (String exp : experience) 
        {
                String lower = exp.toLowerCase();
                if (lower.contains("year")) {
                    // Example: "2 years experience"
                    String[] parts = lower.split(" ");
                    for (String part : parts) {
                        try {
                            return Integer.parseInt(part);
                        } catch (NumberFormatException ignored) {}
                    }
                }
        }
        return 0;
    }


}
