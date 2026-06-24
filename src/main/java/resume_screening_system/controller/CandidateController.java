package resume_screening_system.controller;

import resume_screening_system.model.Candidate;
import resume_screening_system.service.CandidateService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidate")
@CrossOrigin("*")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @PostMapping("/add")
    public Candidate addCandidate(@RequestBody Candidate candidate) {
        return candidateService.addCandidate(candidate);
    }

    @GetMapping("/all")
    public List<Candidate> getAllCandidates() {
        return candidateService.getAllCandidates();
    }
    @DeleteMapping("/delete/{id}")
public String deleteCandidate(
        @PathVariable int id) {

    candidateService.deleteCandidate(id);

    return "Candidate Deleted Successfully";
}
}