package com.example.taxiApp.models.dto.response;

import com.example.taxiApp.models.entity.Tariff;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class OrderForDriverResponse {
    Long orderId;
    String userName;
    String startLocation;
    String endLocation;
    Tariff tariff;
    BigDecimal price;

}
