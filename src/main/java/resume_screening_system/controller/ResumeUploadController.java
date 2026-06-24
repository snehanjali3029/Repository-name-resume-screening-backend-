package resume_screening_system.controller;


import resume_screening_system.dto.ResumeUploadResponse;
import resume_screening_system.utils.PdfUtil;
import resume_screening_system.service.CandidateService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
@RequestMapping("/resume")
@CrossOrigin("*")
public class ResumeUploadController {

    private final CandidateService candidateService;

public ResumeUploadController(
        CandidateService candidateService) {

    this.candidateService = candidateService;
}
    @PostMapping("/upload")
    public ResumeUploadResponse uploadResume(
            @RequestParam("file") MultipartFile file) {

        try {

            File tempFile = File.createTempFile("resume", ".pdf");

            file.transferTo(tempFile);

            String text = PdfUtil.extractText(tempFile);

          int score =
        candidateService.calculateScore(text);

            return new ResumeUploadResponse(text, score);

        } catch (Exception e) {

            e.printStackTrace();

            return new ResumeUploadResponse(
                    "Error reading PDF",
                    0
            );
        }
    }
}