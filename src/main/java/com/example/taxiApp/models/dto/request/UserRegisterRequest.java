package com.example.taxiApp.models.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterRequest {

     String fullName;
     String phone;
     String email;
     String password;
     String role;
}
