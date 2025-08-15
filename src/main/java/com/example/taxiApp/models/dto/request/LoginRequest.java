package com.example.taxiApp.models.dto.request;

import lombok.Data;

@Data
public class LoginRequest {
    String email;
    String password;
}
