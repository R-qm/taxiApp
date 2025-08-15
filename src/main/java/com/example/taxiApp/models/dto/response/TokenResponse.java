package com.example.taxiApp.models.dto.response;


import lombok.Builder;
import lombok.Data;


@Builder
@Data
public class TokenResponse {
    private String accessToken;
    private String refreshToken;
}
