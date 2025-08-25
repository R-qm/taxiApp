package com.example.taxiApp.service;

import com.example.taxiApp.models.dto.request.UserRegisterRequest;
import com.example.taxiApp.models.dto.request.UserUpdateResponse;
import com.example.taxiApp.models.entity.Users;

import org.springframework.security.core.Authentication;

import java.util.List;

public interface UserService {

    void register(UserRegisterRequest userRegisterRequest);
    Users getUserByEmail(String email);
    Users updateUser(Authentication authentication, UserUpdateResponse updateResponse);

    Users createUser(Users user);
    List<Users> getUsers();
    void blockedUnBlockedUser(Long id);
    Users getUserById(Long id);

}
