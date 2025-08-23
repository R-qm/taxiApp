package com.example.taxiApp.controllers;

import com.example.taxiApp.models.dto.request.OrderRequest;
import com.example.taxiApp.models.entity.Orders;
import com.example.taxiApp.service.OrderService;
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

    @PreAuthorize("hasRole('PASSENGER')||('ADMIN')")
    @PostMapping
    public ResponseEntity<?> createOrder(Authentication auth, @RequestBody OrderRequest orderRequest) {
        Orders order = orderService.createOrder(auth, orderRequest);
        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }

    @PreAuthorize("hasRole('PASSENGER')||('ADMIN')")
    @PatchMapping("/{id}")
    public ResponseEntity<?> cancelOrder(Authentication auth, @PathVariable Long id) {
        orderService.cancelOrder(auth, id);
        return new ResponseEntity<>("order cancelled", HttpStatus.OK);
    }


    @PreAuthorize("hasRole('PASSENGER')||('ADMIN')")
    @GetMapping("/my")
    public ResponseEntity<?> getMyOrders(Authentication auth) {
        return new ResponseEntity<>(orderService.getAllPassengerOrders(auth), HttpStatus.OK);
    }



}
