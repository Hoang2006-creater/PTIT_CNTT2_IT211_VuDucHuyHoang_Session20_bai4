package com.re.session20_bai4.controller;

import com.re.session20_bai4.dto.CertificateResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/elearning/study")
@RequiredArgsConstructor
public class StudyController {

    private final StudyService studyService;

    @GetMapping("/my-progress")
    public ProgressResponse progress(){

        return studyService.myProgress();
    }

    @PostMapping("/{courseId}/claim-certificate")
    public CertificateResponse claim(
            @PathVariable Long courseId){

        return studyService.claimCertificate(
                courseId
        );
    }
}