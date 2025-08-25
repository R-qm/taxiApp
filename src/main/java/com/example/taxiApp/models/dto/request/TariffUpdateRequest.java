package com.example.taxiApp.models.dto.request;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TariffUpdateRequest {
    private Long id;
    private String nameTariff;
    private BigDecimal pricePerKm;
}
