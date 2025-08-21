package com.example.taxiApp.service;

import com.example.taxiApp.models.dto.request.UserUpdateResponse;
import com.example.taxiApp.models.entity.Users;

import org.springframework.security.core.Authentication;

import java.util.List;

public interface UserService {
    Users createUser(Users user);
    Users getUserByEmail(String email);
    List<Users> getUsers();
    Users updateUser(Authentication authentication, UserUpdateResponse updateResponse);
    void deleteUser(Long id);
    Users getUserById(Long id);

}
