package resume_screening_system.controller;

import resume_screening_system.dto.MatchRequest;
import resume_screening_system.dto.MatchResult;
import resume_screening_system.model.Candidate;
import resume_screening_system.model.Job;
import resume_screening_system.service.CandidateService;
import resume_screening_system.service.JobService;
import resume_screening_system.service.MatchingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/match")
@CrossOrigin("*")
public class MatchingController {

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private JobService jobService;

    @Autowired
    private MatchingService matchingService;

    @PostMapping
    public MatchResult match(@RequestBody MatchRequest request) {

        Candidate candidate =
    candidateService.getCandidateById(
        request.getCandidateId());

        Job job =
                jobService.getJobById(
                        request.getJobId());

        int percentage =
                matchingService.calculateMatch(
                        candidate.getResumeText(),
                        job.getRequiredSkills());

        return new MatchResult(
                candidate.getName(),
                job.getTitle(),
                percentage
        );
    }
}