package com.example.taxiApp.models.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PassengerOrderRequest {

    @NotNull
    String startLocation;
    @NotNull
    String endLocation;
    @NotNull
    String tariffName;

}
