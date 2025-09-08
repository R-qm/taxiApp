package com.example.taxiApp.models.dto.response;

import com.example.taxiApp.models.entity.Tariff;
import com.example.taxiApp.models.enums.OrderStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class OrderForDriverResponse {
    Long id;
    double distanceToPassenger;
    String name;
    String startLocation;
    String endLocation;
    Double distanceKm;
    String tariff;
    BigDecimal pricePerKm;
    BigDecimal price;
    LocalDateTime createdAt;

}
