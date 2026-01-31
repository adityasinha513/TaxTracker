package com.taxtracker.controller;


import com.taxtracker.service.DocumentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @Autowired
    private Environment environment;

    @PostMapping("/upload/{submissionId}")
    public ResponseEntity<String> uploadDocument(@PathVariable Long submissionId,@RequestParam String fileName,@RequestParam String fileType,
            @RequestParam Long fileSize
    ) {
                        documentService.uploadDocument(
                        submissionId,
                        fileName,
                        fileType,
                        fileSize
                );

        String message = environment.getProperty("document.upload.success");

        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }
}