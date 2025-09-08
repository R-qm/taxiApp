package com.example.taxiApp.models.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TariffResponse {

    String name;
    BigDecimal pricePerKm;
    Boolean active;

}
