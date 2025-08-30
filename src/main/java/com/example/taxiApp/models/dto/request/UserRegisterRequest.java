package com.example.taxiApp.models.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterRequest {

     @NotNull
     String fullName;

     @NotNull
     String phone;

     @NotNull
     @NotBlank
     @Email
     String email;

     @NotNull
     @NotBlank
     String password;

     @NotNull
     String role;
}
