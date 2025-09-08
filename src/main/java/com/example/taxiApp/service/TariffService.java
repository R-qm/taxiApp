package com.example.taxiApp.service;

import com.example.taxiApp.models.dto.request.TariffRequest;
import com.example.taxiApp.models.dto.request.TariffUpdateRequest;
import com.example.taxiApp.models.dto.response.TariffResponse;
import com.example.taxiApp.models.entity.Tariff;

import java.util.List;

public interface TariffService {
    Tariff createTariff(TariffRequest tariff);
    Tariff updateTariff(TariffUpdateRequest tariff);
    Tariff getTariffById(Long id);
    List<TariffResponse> getAllTariffs();
    void deleteTariff(Long id);
    Tariff getTariffByName(String tariffName);
}
