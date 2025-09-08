package com.example.taxiApp.controllers;

import com.example.taxiApp.service.OrderService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/Orders")
public class OrderController {

    private final OrderService orderService;

    @Tag(name = "Driver")
    @PreAuthorize("hasRole('DRIVER')")
    @GetMapping("/orders")
    public ResponseEntity<?> getOrders(Authentication authentication) {
        return new ResponseEntity<>(orderService.getOrders(authentication), HttpStatus.OK);
    }


}
