package backend.DTO;

import java.util.List;

public class SkillGapResultDTO {

    private List<String> matchedSkills;
    private List<String> missingSkills;
    private double skillMatchScore;

    public List<String> getMatchedSkills() {
        return matchedSkills;
    }

    public void setMatchedSkills(List<String> matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }

    public double getSkillMatchScore(){
        return skillMatchScore;
    }

    public void setSkillMatchScore(double skillMatchScore){
        this.skillMatchScore = skillMatchScore;
    }
}
