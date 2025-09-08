package com.example.taxiApp.models.dto.response;

import com.example.taxiApp.models.entity.Tariff;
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
    Long orderId;
    String userName;
    String startLocation;
    String endLocation;
    Double distanceKm;
    Tariff tariff;
    BigDecimal price;
    LocalDateTime createdAt;

}
