package com.example.config.security.controller;

import com.example.config.security.dto.AuthenticationRequest;
import com.example.config.security.dto.AuthenticationResponse;
import com.example.config.security.repo.UserRepo;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private UserRepo userRepo;

    public AuthenticationController(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    //    Request es lo que pide, response es lo que devuelve
    @PostMapping
    public ResponseEntity<AuthenticationResponse> login(@RequestBody @Valid AuthenticationRequest e) {
        return null;
    }
}
