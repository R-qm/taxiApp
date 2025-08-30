package com.example.taxiApp.models.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TariffUpdateRequest {

    @NotNull
    private Long id;
    @NotNull
    private String nameTariff;
    @NotNull
    private BigDecimal pricePerKm;
}
