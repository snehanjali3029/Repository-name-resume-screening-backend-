package resume_screening_system.controller;

import resume_screening_system.dto.RankedCandidate;
import resume_screening_system.model.Job;
import resume_screening_system.service.CandidateService;
import resume_screening_system.service.JobService;
import resume_screening_system.service.RankingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ranking")
@CrossOrigin("*")
public class RankingController {

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private JobService jobService;

    @Autowired
    private RankingService rankingService;

    @GetMapping("/{jobId}")
    public List<RankedCandidate> rankCandidates(
            @PathVariable int jobId) {

        Job job = jobService.getJobById(jobId);

        return rankingService.rankCandidates(
                candidateService.getAllCandidates(),
                job
        );
    }
}
