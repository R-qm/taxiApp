package com.example.taxiApp.controllers;

import com.example.taxiApp.service.DriverService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/driver")
public class DriverController {

    private final DriverService driverService;

    @PostMapping("/Location")
    public ResponseEntity<?> updateLocation(Authentication authentication, @RequestParam String location) {
        return new ResponseEntity<>(driverService.updateLocation(authentication,location), HttpStatus.OK);
    }
    @PreAuthorize("hasRole('DRIVER')")
    @GetMapping("/orders")
    public ResponseEntity<?> getOrders(Authentication authentication) {
        return new ResponseEntity<>(driverService.getOrders(authentication), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('DRIVER')")
    @PatchMapping("/{id}/accept")
    public ResponseEntity<?> acceptOrder(Authentication authentication, @PathVariable Long id) {
        return new ResponseEntity<>(driverService.acceptOrder(authentication,id), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('DRIVER')")
    @PatchMapping("/{id}/start")
    public ResponseEntity<?> startOrder(Authentication authentication, @PathVariable Long id) {
        return new ResponseEntity<>(driverService.startOrder(authentication,id), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('PASSENGER')||('ADMIN')")
    @PatchMapping("/{id}/completed")
    public ResponseEntity<?> completeOrder(Authentication authentication, @PathVariable Long id) {
        return new ResponseEntity<>(driverService.completeOrder(authentication,id), HttpStatus.OK);
    }

}
