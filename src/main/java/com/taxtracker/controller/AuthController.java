package com.taxtracker.controller;

import com.taxtracker.dto.request.LoginRequest;
import com.taxtracker.dto.request.RegisterRequest;

import com.taxtracker.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private Environment environment;

//    @PostMapping("/login")
//    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
//    	
//        authService.login(request);
//
//        String message = environment.getProperty("auth.login.success");
//
//        return new ResponseEntity<>(message, HttpStatus.OK);
//    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {

        authService.login(request);

        return ResponseEntity.ok("LOGIN WORKING");
    }

//    @PostMapping("/register")
//    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
//    	
//        authService.register(request);
//
//        String message = environment.getProperty("auth.register.success");
//
//        return new ResponseEntity<>(message, HttpStatus.CREATED);
//    }
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {

        authService.register(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("REGISTER WORKING");
    }
}