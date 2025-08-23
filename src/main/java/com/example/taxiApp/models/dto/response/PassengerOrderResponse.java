package com.example.taxiApp.models.dto.response;

import com.example.taxiApp.models.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PassengerOrderResponse {
    Long id;
    String name;
    String startLocation;
    String endLocation;
    Double distanceKm;
    String tariff;
    BigDecimal price;
    OrderStatus status;
    Instant createdAt;

}
