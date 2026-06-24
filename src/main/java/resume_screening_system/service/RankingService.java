package resume_screening_system.service;

import resume_screening_system.dto.RankedCandidate;
import resume_screening_system.model.Candidate;
import resume_screening_system.model.Job;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class RankingService {

    private final MatchingService matchingService;

    public RankingService(MatchingService matchingService) {
        this.matchingService = matchingService;
    }

    public List<RankedCandidate> rankCandidates(
            List<Candidate> candidates,
            Job job) {

        List<RankedCandidate> ranked = new ArrayList<>();

        for (Candidate candidate : candidates) {

            int percentage =
                    matchingService.calculateMatch(
                            candidate.getResumeText(),
                            job.getRequiredSkills());

            ranked.add(
                    new RankedCandidate(
                            candidate.getName(),
                            percentage
                    )
            );
        }

        ranked.sort(
                Comparator.comparingInt(
                        RankedCandidate::getMatchPercentage)
                        .reversed()
        );

        return ranked;
    }
}