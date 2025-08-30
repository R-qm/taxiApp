package com.example.taxiApp.models.dto.response;

import com.example.taxiApp.models.enums.OrderStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class PassengerOrderResponse {
    Long id;
    String name;
    String startLocation;
    String endLocation;
    Double distanceKm;
    String tariff;
    BigDecimal pricePerKm;
    BigDecimal price;
    OrderStatus status;
    LocalDateTime createdAt;

}
