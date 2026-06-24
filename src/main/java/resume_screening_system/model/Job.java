package resume_screening_system.model;

public class Job {

    private Integer id;
    private String title;
    private String requiredSkills;

    public Job() {
    }

    public Job(Integer id, String title, String requiredSkills) {
        this.id = id;
        this.title = title;
        this.requiredSkills = requiredSkills;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(String requiredSkills) {
        this.requiredSkills = requiredSkills;
    }
}