package resume_screening_system.dto;

public class MatchResult {

    private String candidateName;
    private String jobTitle;
    private int matchPercentage;

    public MatchResult(String candidateName,
                       String jobTitle,
                       int matchPercentage) {

        this.candidateName = candidateName;
        this.jobTitle = jobTitle;
        this.matchPercentage = matchPercentage;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public int getMatchPercentage() {
        return matchPercentage;
    }
}