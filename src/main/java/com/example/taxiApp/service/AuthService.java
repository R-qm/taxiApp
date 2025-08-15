package com.example.taxiApp.service;


import com.example.taxiApp.models.dto.response.AuthResponse;
import com.example.taxiApp.models.dto.request.LoginRequest;
import com.example.taxiApp.models.dto.request.UserRegisterRequest;
import com.example.taxiApp.models.entity.Users;

public interface AuthService {
    Users register(UserRegisterRequest userRegisterRequest);
    AuthResponse login(LoginRequest loginRequest);
}
