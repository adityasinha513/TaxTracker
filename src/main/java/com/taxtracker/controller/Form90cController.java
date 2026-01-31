package com.taxtracker.controller;

import com.taxtracker.dto.request.FormSaveRequest;
import com.taxtracker.dto.request.FormSubmitRequest;
import com.taxtracker.service.Form90cService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/forms/90c")
public class Form90cController {

    @Autowired
    private Form90cService form90cService;

    @Autowired
    private Environment environment;

    @PostMapping("/save/{userId}")
    public ResponseEntity<String> saveDraft( @PathVariable Long userId,@RequestBody FormSaveRequest request
    ) {
        form90cService.saveDraft(userId, request);

        String message = environment.getProperty("form.save.success");

        return new ResponseEntity<>(message, HttpStatus.OK);
    }


    @PostMapping("/submit/{userId}")
    public ResponseEntity<String> submitForm( @PathVariable Long userId,@RequestBody FormSubmitRequest request) {
        form90cService.submitForm(userId, request);

        String message = environment.getProperty(
        		"form.submit.success"
        );

        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }
}