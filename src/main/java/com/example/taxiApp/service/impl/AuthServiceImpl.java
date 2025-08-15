package com.example.taxiApp.service.impl;

import com.example.taxiApp.dao.UserRepository;
import com.example.taxiApp.models.dto.response.AuthResponse;
import com.example.taxiApp.models.dto.request.LoginRequest;
import com.example.taxiApp.models.dto.request.UserRegisterRequest;
import com.example.taxiApp.models.entity.Users;
import com.example.taxiApp.models.enums.Role;
import com.example.taxiApp.models.enums.UserStatus;
import com.example.taxiApp.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    @Override

    public Users register(UserRegisterRequest registerRequest) {
        Users users = new Users();
        users.setEmail(registerRequest.getEmail());
        users.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        users.setFullName(registerRequest.getFullName());
        users.setPhone(registerRequest.getPhone());
        users.setUserStatus(UserStatus.ACTIVE);
        if(registerRequest.getRole().equals("PASSENGER")){
            users.setRole(Role.ROLE_PASSENGER);
        }
        if (registerRequest.getRole().equals("DRIVER")){
            users.setRole(Role.ROLE_DRIVER);
        }
        return userRepository.save(users);
    }

    @Transactional
    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        if (userRepository.findUserByEmail(loginRequest.getEmail()) != null) {
            System.out.println(userRepository.findUserByEmail(loginRequest.getEmail()));
        }
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
            Users currentUsers = (Users) authentication.getPrincipal();
            String accessToken =jwtService.generateToken(currentUsers,"access");
            String refreshToken =jwtService.generateToken(currentUsers,"refresh");
            return AuthResponse.builder().accessToken(accessToken).refreshToken(refreshToken).build();
        }
    }

