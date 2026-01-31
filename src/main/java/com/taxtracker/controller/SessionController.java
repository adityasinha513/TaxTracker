package com.taxtracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.taxtracker.service.SessionService;

@RestController
@RequestMapping("/api/session")
public class SessionController {

    @Autowired
    private SessionService sessionService;

    @Autowired
    private Environment environment;

    @PostMapping("/logout")
    public ResponseEntity<String> logout(
            @RequestHeader("Authorization") String authorizationHeader
    ) {
       
        String sessionToken = authorizationHeader.replace("Bearer ", "");

        sessionService.logout(sessionToken);

        String message = environment.getProperty(
                "auth.logout.success",
                "Logged out successfully"
        );

        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}