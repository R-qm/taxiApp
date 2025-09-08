package com.example.taxiApp.mapping;

import com.example.taxiApp.models.dto.response.TariffResponse;
import com.example.taxiApp.models.entity.Tariff;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TariffMapping {

    TariffResponse toResponse(Tariff tariff);
    Tariff toEntity(TariffResponse tariffResponse);
    List<TariffResponse> toResponseList(List<Tariff> tariffs);
    List<Tariff> toEntityList(List<TariffResponse> tariffs);


}
