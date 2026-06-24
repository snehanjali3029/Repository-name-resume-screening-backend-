package resume_screening_system.dto;

public class RankedCandidate {

    private String name;
    private int matchPercentage;

    public RankedCandidate() {
    }

    public RankedCandidate(String name, int matchPercentage) {
        this.name = name;
        this.matchPercentage = matchPercentage;
    }

    public String getName() {
        return name;
    }

    public int getMatchPercentage() {
        return matchPercentage;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMatchPercentage(int matchPercentage) {
        this.matchPercentage = matchPercentage;
    }
}