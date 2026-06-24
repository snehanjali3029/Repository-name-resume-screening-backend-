package resume_screening_system.controller;

import resume_screening_system.model.Candidate;
import resume_screening_system.service.CandidateService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidate")
@CrossOrigin("*")
public class ShortlistingController {

    @Autowired
    private CandidateService candidateService;

    @GetMapping("/shortlisted")
    public List<Candidate> getShortlistedCandidates() {
        return candidateService.getShortlistedCandidates();
    }
}