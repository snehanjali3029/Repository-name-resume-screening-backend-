package resume_screening_system.model;

public class Candidate {

    private Integer id;
    private String name;
    private String email;
    private String resumeText;
    private Integer score;

    public Candidate() {
    }

    public Candidate(Integer id, String name, String email,
                     String resumeText, Integer score) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.resumeText = resumeText;
        this.score = score;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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

    public String getResumeText() {
        return resumeText;
    }

    public void setResumeText(String resumeText) {
        this.resumeText = resumeText;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}