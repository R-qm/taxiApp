package com.example.taxiApp.models.dto.response;

import java.time.LocalDateTime;

public record ErrorResponseDto(
        String message,
        String detailsMessage,
        LocalDateTime errorTime
) {
}
