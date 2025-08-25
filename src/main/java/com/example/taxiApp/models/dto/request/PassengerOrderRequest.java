package com.example.taxiApp.models.dto.request;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PassengerOrderRequest {
    String startLocation;
    String endLocation;
    String tariffName;

}
