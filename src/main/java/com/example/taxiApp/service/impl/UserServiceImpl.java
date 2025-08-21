package com.example.taxiApp.service.impl;

import com.example.taxiApp.dao.UserRepository;
import com.example.taxiApp.models.dto.request.UserUpdateResponse;
import com.example.taxiApp.models.entity.Users;
import com.example.taxiApp.models.enums.UserStatus;
import com.example.taxiApp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;


    @Override
    public Users createUser(Users user) {
        return userRepository.save(user);
    }

    @Override
    public Users getUserByEmail(String email) {
        return userRepository.findUserByEmail(email);
    }

    @Override
    public List<Users> getUsers() {
        return userRepository.findAll();
    }

    @Override
    public Users updateUser(Authentication authentication, UserUpdateResponse updateResponse) {
        Users users = (Users) userRepository.findUserByEmail(authentication.getName());
        users.setFullName(updateResponse.getFullName());
        users.setPhone(updateResponse.getPhone());
        users.setEmail(updateResponse.getEmail());
        users.setPassword(updateResponse.getPassword());
        return userRepository.save(users);
    }

    @Override
    public void deleteUser(Long id) {
        Optional<Users> user = userRepository.findById(id);
        if (user.get().getUserStatus() == UserStatus.BLOCKED) {
            throw new RuntimeException("User is blocked");
        }
        if (user.isPresent()) {
            user.get().setUserStatus(UserStatus.BLOCKED);
        }else {
            throw new RuntimeException("User not found");
        }
        userRepository.save(user.get());
    }

    @Override
    public Users getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found")
        );
    }
}
