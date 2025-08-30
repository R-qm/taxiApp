package com.example.taxiApp.service.impl;


import com.example.taxiApp.repository.UserRepository;
import com.example.taxiApp.models.entity.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users = userRepository.findUserByEmail(username);
        if (users == null) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }
        return users;
    }
}
