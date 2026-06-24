package resume_screening_system.dto;

public class ResumeUploadResponse {

    private String extractedText;
    private int score;

    public ResumeUploadResponse() {
    }

    public ResumeUploadResponse(String extractedText, int score) {
        this.extractedText = extractedText;
        this.score = score;
    }

    public String getExtractedText() {
        return extractedText;
    }

    public void setExtractedText(String extractedText) {
        this.extractedText = extractedText;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}