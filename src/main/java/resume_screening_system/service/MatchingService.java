package resume_screening_system.service;

import org.springframework.stereotype.Service;

@Service
public class MatchingService {

    public int calculateMatch(String resumeText,
                              String requiredSkills) {

        String[] resumeSkills =
                resumeText.toLowerCase().split(" ");

        String[] jobSkills =
                requiredSkills.toLowerCase().split(" ");

        int matched = 0;

        for (String jobSkill : jobSkills) {

            for (String resumeSkill : resumeSkills) {

                if (jobSkill.equals(resumeSkill)) {
                    matched++;
                    break;
                }
            }
        }

        return (matched * 100) / jobSkills.length;
    }
}