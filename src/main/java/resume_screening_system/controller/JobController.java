package resume_screening_system.controller;

import resume_screening_system.model.Job;
import resume_screening_system.service.JobService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/job")
@CrossOrigin("*")
public class JobController {

    @Autowired
    private JobService service;

    @PostMapping("/add")
    public Job addJob(@RequestBody Job job) {
        return service.addJob(job);
    }

    @GetMapping("/all")
    public List<Job> getAllJobs() {
        return service.getAllJobs();
    }
}