package com.example.taxiApp.models.dto.request;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
@Data
@Builder
public class TariffRequest {
    private String name;
    private BigDecimal pricePerKm;

}
