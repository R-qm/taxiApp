package com.example.taxiApp.models.dto.response;


import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;


@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TokenResponse {
    private String accessToken;
    private String refreshToken;
}
