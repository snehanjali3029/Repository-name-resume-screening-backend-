package resume_screening_system.service;

import resume_screening_system.model.Candidate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CandidateService {

    private List<Candidate> candidates = new ArrayList<>();
    private int idCounter = 1;

    public Candidate addCandidate(Candidate c) {

        int score = calculateScore(c.getResumeText());
        c.setScore(score);

        c.setId(idCounter++);
        candidates.add(c);

        return c;
    }

    public List<Candidate> getAllCandidates() {
        return candidates;
    }

    public Candidate getCandidateById(int id) {

        for (Candidate c : candidates) {
            if (c.getId() == id) {
                return c;
            }
        }

        return null;
    }

    public int calculateScore(String resumeText){

        if (resumeText == null || resumeText.isEmpty()) {
            return 0;
        }

        int score = 0;

        String text = resumeText.toLowerCase();

        if (text.contains("java")) score += 20;
        if (text.contains("spring")) score += 20;
        if (text.contains("sql")) score += 15;
        if (text.contains("html")) score += 10;
        if (text.contains("css")) score += 10;
        if (text.contains("react")) score += 15;
        if (text.contains("javascript")) score += 10;

        return Math.min(score, 100);
    }

    public List<Candidate> getShortlistedCandidates() {

        List<Candidate> shortlisted = new ArrayList<>();

        for (Candidate c : candidates) {

            if (c.getScore() >= 70) {
                shortlisted.add(c);
            }
        }

        return shortlisted;
    }

    // DELETE CANDIDATE
    public void deleteCandidate(int id) {

        candidates.removeIf(
            candidate -> candidate.getId() == id
        );
    }
}