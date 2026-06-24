package resume_screening_system.service;

import resume_screening_system.model.Job;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobService {

    private List<Job> jobs = new ArrayList<>();
    private int idCounter = 1;

    public Job addJob(Job job) {
        job.setId(idCounter++);
        jobs.add(job);
        return job;
    }

    public List<Job> getAllJobs() {
        return jobs;
    }
    public Job getJobById(int id) {

    for (Job job : jobs) {

        if (job.getId() == id) {
            return job;
        }
    }

    return null;
}
}