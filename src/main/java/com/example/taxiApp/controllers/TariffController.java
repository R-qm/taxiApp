package com.example.taxiApp.controllers;

import com.example.taxiApp.mapping.TariffMapping;
import com.example.taxiApp.models.dto.request.TariffRequest;
import com.example.taxiApp.models.dto.request.TariffUpdateRequest;
import com.example.taxiApp.models.dto.response.TariffResponse;
import com.example.taxiApp.models.entity.Tariff;
import com.example.taxiApp.repository.TariffRepository;
import com.example.taxiApp.service.TariffService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/tariff")
public class TariffController {

    private final TariffService tariffService;
    private final TariffMapping tariffMapping;


    @Tag(name = "Passenger")
    @PreAuthorize("hasRole('PASSENGER')||('ADMIN')")
    @GetMapping("/getAll")
    public ResponseEntity<?> getTariffs() {
        return new ResponseEntity<>(tariffService.getAllTariffs(), HttpStatus.OK);
    }

    @Tag(name = "Admin")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create")
    public ResponseEntity<?> createTariff(@RequestBody TariffRequest tariffRequest) {
        Tariff tariff = tariffService.createTariff(tariffRequest);
        return new ResponseEntity<>(tariff, HttpStatus.CREATED);
    }


    @Tag(name = "Admin")
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/tariffUpdate")
    public ResponseEntity<?> updateTariff(@RequestBody TariffUpdateRequest tariffUpdateRequest) {
        Tariff tariff = tariffService.updateTariff(tariffUpdateRequest);
        return new ResponseEntity<>(tariff, HttpStatus.OK);
    }


    @Tag(name = "Admin")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<?> getTariffById(@PathVariable Long id) {
        Tariff tariff = tariffService.getTariffById(id);
        return new ResponseEntity<>(tariff, HttpStatus.OK);
    }

    @Tag(name = "Admin")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<?> getAllTariffs() {
        List<TariffResponse> tariffs = tariffService.getAllTariffs();
        return new ResponseEntity<>(tariffMapping.toEntityList(tariffs), HttpStatus.OK);
    }

    @Tag(name = "Admin")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/deleted")
    public ResponseEntity<?> deleteTariff(@RequestParam Long id) {
        tariffService.deleteTariff(id);
        return new ResponseEntity<>("no active",HttpStatus.OK);
    }

}
