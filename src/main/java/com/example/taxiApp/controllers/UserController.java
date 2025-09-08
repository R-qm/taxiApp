package com.example.taxiApp.controllers;

import com.example.taxiApp.models.dto.request.UserRegisterRequest;
import com.example.taxiApp.models.entity.Users;
import com.example.taxiApp.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;


    @PermitAll
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserRegisterRequest userRegisterRequest) {
        userService.register(userRegisterRequest);
        return new ResponseEntity<>("successful registration", HttpStatus.CREATED);
    }

    @PermitAll
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserRegisterRequest userRegisterRequest) {
        return new ResponseEntity<>("successful login", HttpStatus.CREATED);
    }

    @Tag(name = "Admin")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create")
    public ResponseEntity<?> createUser(@RequestBody Users user) {
        return new ResponseEntity<>(userService.createUser(user),HttpStatus.CREATED);
    }

    @Tag(name = "Admin")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/deleted")
    public ResponseEntity<String> deleteUser(@RequestParam Long id) {
        userService.blockedUnBlockedUser(id);
        return new ResponseEntity<>("Deleted", HttpStatus.OK);
    }

    @Tag(name = "Admin")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<Users>> getAllUsers() {
        return new ResponseEntity<>(userService.getUsers(), HttpStatus.OK);
    }


    @Tag(name = "Admin")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<Users> getUserById(@PathVariable Long id) {
        return new ResponseEntity<>(userService.getUserById(id), HttpStatus.OK);
    }

}
