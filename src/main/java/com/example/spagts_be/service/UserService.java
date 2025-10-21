package com.example.spagts_be.service;

import com.example.spagts_be.dto.auth.AuthRequest;
import com.example.spagts_be.dto.auth.UserResponse;
import com.example.spagts_be.entity.User;
import com.example.spagts_be.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserResponse getMe(Authentication auth) {
        User user = (User) auth.getPrincipal();
        return new UserResponse(user.getName(), user.getEmail(), user.getRole());
    }
}
