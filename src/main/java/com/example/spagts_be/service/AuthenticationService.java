package com.example.spagts_be.service;

//import com.example.spagts_be.dto.auth.AuthRequest;

import com.example.spagts_be.config.SecurityConfig;
import com.example.spagts_be.dto.auth.AuthResponse;
import com.example.spagts_be.dto.auth.LoginRequest;
import com.example.spagts_be.dto.user.UserResponse;
import com.example.spagts_be.entity.User;
import com.example.spagts_be.exception.BaseException;
import com.example.spagts_be.exception.ErrorCodeNum;
import com.example.spagts_be.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;
    private final CloudinaryService cloudinaryService;
    private final SecurityConfig SecurityConfig;
    private final JwtService jwtService;

    public AuthResponse authenticate(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BaseException(ErrorCodeNum.INVALID_USER_CREDENTIALS, HttpStatus.BAD_REQUEST));
        if (!SecurityConfig.passwordEncoder().matches(request.getPassword(), user.getPassword())) {
            throw new BaseException(ErrorCodeNum.INVALID_USER_CREDENTIALS, HttpStatus.BAD_REQUEST);
        }
        String token = jwtService.generateToken(user);
        return new AuthResponse(token, new UserResponse(user.getId(), user.getName(), cloudinaryService.getImageUrl(user.getImageKey()), user.getEmail(), user.getRole()));
    }
}

