package com.nexus.management.controller;

import com.nexus.management.dto.requestDto.LoginRequest;
import com.nexus.management.dto.responseDto.LoginResponse;
import com.nexus.management.service.AuthenicationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    private final AuthenicationService authenicationService;

    @Autowired
    private AuthenticationController(AuthenicationService authenicationService) {
        this.authenicationService = authenicationService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(authenicationService.login(request));
    }
}
