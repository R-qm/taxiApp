package com.example.taxiApp.models.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterRequest {

    private String fullName;
    private String phone;
    private String email;
    private String password;
    private String role;
}
