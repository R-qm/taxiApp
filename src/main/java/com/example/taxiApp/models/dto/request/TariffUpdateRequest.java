package com.example.taxiApp.models.dto.request;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class TariffUpdateRequest {
    private Long id;
    private BigDecimal pricePerKm;
}
