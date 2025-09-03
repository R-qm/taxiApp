package com.example.taxiApp.service.impl;

import com.example.taxiApp.repository.UserRepository;
import com.example.taxiApp.models.dto.request.UserRegisterRequest;
import com.example.taxiApp.models.dto.request.UserUpdateResponse;
import com.example.taxiApp.models.entity.Users;
import com.example.taxiApp.models.enums.Role;
import com.example.taxiApp.models.enums.UserStatus;
import com.example.taxiApp.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void register(UserRegisterRequest registerRequest) {

       if(userRepository.findUserByEmail(registerRequest.getEmail()) == null){
           Users users = new Users();
           users.setEmail(registerRequest.getEmail());
           users.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
           users.setFullName(registerRequest.getFullName());
           users.setPhone(registerRequest.getPhone());
           users.setUserStatus(UserStatus.ACTIVE);

           if(registerRequest.getRole().equals("PASSENGER")){
               users.setRole(Role.ROLE_PASSENGER);

           }else if (registerRequest.getRole().equals("DRIVER")){
               users.setRole(Role.ROLE_DRIVER);

           }else{
               throw new IllegalArgumentException("Invalid role");
           }
           userRepository.save(users);
           }else{
           throw new IllegalArgumentException("User with this email already exists");
       }

    }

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
    public void blockedUnBlockedUser(Long id) {
        Optional<Users> user = userRepository.findById(id);
        if (user.isPresent()) {
            if (user.get().getUserStatus() == UserStatus.ACTIVE) {
                user.get().setUserStatus(UserStatus.BLOCKED);
            }else{
                user.get().setUserStatus(UserStatus.ACTIVE);}
        }else {
            throw new EntityNotFoundException(String.format("User with id %s not found", id));
        }
        userRepository.save(user.get());
    }

    @Override
    public Users getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("User not found")
        );
    }
}
