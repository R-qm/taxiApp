package com.example.taxiApp.controllers;

import com.example.taxiApp.models.dto.response.AuthResponse;
import com.example.taxiApp.models.dto.request.LoginRequest;
import com.example.taxiApp.models.dto.request.UserRegisterRequest;
import com.example.taxiApp.service.AuthService;
import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PermitAll
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserRegisterRequest userRegisterRequest) {
        return new ResponseEntity<>(authService.register(userRegisterRequest), HttpStatus.CREATED);
    }

    @PermitAll
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        AuthResponse user = authService.login(loginRequest);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }


}
