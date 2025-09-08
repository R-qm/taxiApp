package com.example.taxiApp.service.impl;

import com.example.taxiApp.mapping.TariffMapping;
import com.example.taxiApp.models.dto.response.TariffResponse;
import com.example.taxiApp.repository.TariffRepository;
import com.example.taxiApp.models.dto.request.TariffRequest;
import com.example.taxiApp.models.dto.request.TariffUpdateRequest;
import com.example.taxiApp.models.entity.Tariff;
import com.example.taxiApp.service.TariffService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TariffServiceImpl implements TariffService {

    private final TariffMapping  tariffMapping;
    private final TariffRepository tariffRepository;
    @Override
    public Tariff createTariff(TariffRequest tariff) {
        Tariff newTariff = new Tariff();
        newTariff.setName(tariff.getName());
        newTariff.setPricePerKm(tariff.getPricePerKm());
        newTariff.setActive(true);
        return tariffRepository.save(newTariff);
    }

    @Override
    public Tariff updateTariff(TariffUpdateRequest tariff) {
        Tariff updateTariff = tariffRepository.findById(tariff.getId()).orElseThrow(
                () -> new EntityNotFoundException("Tariff not found")
        );
        updateTariff.setName(tariff.getNameTariff());
        updateTariff.setPricePerKm(tariff.getPricePerKm());
        return tariffRepository.save(updateTariff);
    }

    @Override
    public Tariff getTariffById(Long id) {
        return tariffRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Tariff not found")
        );
    }

    @Override
    public List<TariffResponse> getAllTariffs() {
        List<Tariff> tariffs = tariffRepository.findAll();
        return tariffMapping.toResponseList(tariffs);
    }

    @Override
    public void deleteTariff(Long id) {
        Tariff tariff = tariffRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Tariff not found")
        );
          tariff.setActive(false);
          tariffRepository.save(tariff);
    }

    @Override
    public Tariff getTariffByName(String tariffName) {
        Optional<Tariff> tariff = Optional.ofNullable(tariffRepository.findByName(tariffName));
        if (tariff.isPresent()) {
            return tariff.get();
        }else{
            throw new EntityNotFoundException("Tariff not found");
        }
    }
}
