package com.example.taxiApp.controllers;

import com.example.taxiApp.service.DriverService;
import io.swagger.v3.oas.annotations.tags.Tag;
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

    @Tag(name = "Driver")
    @PreAuthorize("hasRole('DRIVER')")
    @PostMapping("/Location")
    public ResponseEntity<?> updateLocation(Authentication authentication, @RequestParam String location) {
        return new ResponseEntity<>(driverService.updateLocation(authentication,location), HttpStatus.OK);
    }


    @Tag(name = "Driver")
    @PreAuthorize("hasRole('DRIVER')")
    @PatchMapping("/{id}/accept")
    public ResponseEntity<?> acceptOrder(Authentication authentication, @PathVariable Long id) {
        return new ResponseEntity<>(driverService.acceptOrder(authentication,id), HttpStatus.OK);
    }

    @Tag(name = "Driver")
    @PreAuthorize("hasRole('DRIVER')")
    @PatchMapping("/{id}/start")
    public ResponseEntity<?> startOrder(Authentication authentication, @PathVariable Long id) {
        return new ResponseEntity<>(driverService.startOrder(authentication,id), HttpStatus.OK);
    }

    @Tag(name = "Driver")
    @PreAuthorize("hasRole('DRIVER')")
    @PatchMapping("/{id}/completed")
    public ResponseEntity<?> completeOrder(Authentication authentication, @PathVariable Long id) {
        return new ResponseEntity<>(driverService.completeOrder(authentication,id), HttpStatus.OK);
    }




}
