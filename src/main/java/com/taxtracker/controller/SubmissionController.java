package com.taxtracker.controller;

import com.taxtracker.service.SubmissionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    @Autowired
    private SubmissionService submissionService;

    @Autowired
    private Environment environment;

    @PostMapping("/{formId}")
    public ResponseEntity<String> createSubmission(
            @PathVariable Long formId
    ) {
        submissionService.createSubmission(formId);

        String message = environment.getProperty(
                "submission.create.success",
                "Form submitted successfully"
        );

        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/{formId}")
    public ResponseEntity<String> getSubmission(
            @PathVariable Long formId
    ) {
        submissionService.getSubmission(formId);

        String message = environment.getProperty(
                "submission.fetch.success",
                "Submission details fetched successfully"
        );

        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}