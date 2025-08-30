package com.example.taxiApp.controllers;

import com.example.taxiApp.models.dto.request.PassengerOrderRequest;
import com.example.taxiApp.models.entity.Orders;
import com.example.taxiApp.models.entity.Tariff;
import com.example.taxiApp.service.OrderService;
import com.example.taxiApp.service.TariffService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/passenger/orders")
public class PassengerController {

    private final OrderService orderService;
    private final TariffService tariffService;

    @PreAuthorize("hasRole('PASSENGER')||('ADMIN')")
    @PostMapping
    public ResponseEntity<?> createOrder(Authentication auth, @RequestBody PassengerOrderRequest passengerOrderRequest) {
        return new ResponseEntity<>(orderService.createOrder(auth, passengerOrderRequest), HttpStatus.CREATED);
    }


    @PreAuthorize("hasRole('PASSENGER')||('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<?> getTariffById(@PathVariable Long id) {
        Tariff tariff = tariffService.getTariffById(id);
        return new ResponseEntity<>(tariff, HttpStatus.OK);
    }

    @PreAuthorize("hasRole('PASSENGER')||('ADMIN')")
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<?> cancelOrder(Authentication auth, @PathVariable Long id) {
        orderService.cancelOrder(auth, id);
        return new ResponseEntity<>("order cancelled", HttpStatus.OK);
    }


    @PreAuthorize("hasRole('PASSENGER')||('ADMIN')")
    @GetMapping("/my")
    public ResponseEntity<?> getMyOrders(Authentication auth) {
        return new ResponseEntity<>(orderService.getAllPassengerOrders(auth), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('PASSENGER')||('ADMIN')")
    @GetMapping("/myS")
    public ResponseEntity<?> getMyOrdersSortedByData(Authentication auth) {
        return new ResponseEntity<>(orderService.getAllPassengerOrdersSortedDate(auth), HttpStatus.OK);
    }



}
