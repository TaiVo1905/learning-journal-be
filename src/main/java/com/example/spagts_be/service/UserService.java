package com.example.spagts_be.service;

//import com.example.spagts_be.dto.auth.AuthRequest;

import com.example.spagts_be.config.SecurityConfig;
import com.example.spagts_be.dto.success.SuccessResponse;
import com.example.spagts_be.dto.user.*;
import com.example.spagts_be.entity.Role;
import com.example.spagts_be.entity.User;
import com.example.spagts_be.exception.BaseException;
import com.example.spagts_be.exception.ErrorCodeNum;
import com.example.spagts_be.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final SecurityConfig securityConfig;
    private final CloudinaryService cloudinaryService;

    public UserResponse getMe(Authentication auth) {
        User user = (User) auth.getPrincipal();
        return new UserResponse(user.getId(), user.getName(), cloudinaryService.getImageUrl(user.getImageKey()), user.getEmail(), user.getRole());
    }

    public UserResponse getByIdAndRole(Long id, Optional<Role> role) {
        User user = userRepository.findByIdAndRole(id, role)
                .orElseThrow(() -> new BaseException(ErrorCodeNum.USER_NOT_FOUND, HttpStatus.NOT_FOUND));
        return new UserResponse(user.getId(), user.getName(), cloudinaryService.getImageUrl(user.getImageKey()), user.getEmail(), user.getRole());
    }

    ;

    public List<UserResponse> getAll() {
        List<User> users = userRepository.findAll();
        return users.stream().map(user -> {
            return new UserResponse(user.getId(), user.getName(), cloudinaryService.getImageUrl(user.getImageKey()), user.getEmail(), user.getRole());
        }).collect(Collectors.toList());
    }

    public UserResponse create(UserCreateRequest req) {
        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            throw new BaseException(ErrorCodeNum.USER_ALREADY_EXISTS, HttpStatus.BAD_REQUEST);
        }
        User newUser = new User();
        newUser.setName(req.getName());
        newUser.setEmail(req.getEmail());
        newUser.setPassword(securityConfig.passwordEncoder().encode(req.getPassword()));
        newUser.setRole(req.getRole());
        userRepository.save(newUser);
        return new UserResponse(newUser.getId(), newUser.getName(), cloudinaryService.getImageUrl(newUser.getImageKey()), newUser.getEmail(), newUser.getRole());
    }

    public UserResponse getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BaseException(ErrorCodeNum.USER_NOT_FOUND, HttpStatus.NOT_FOUND));
        return new UserResponse(user.getId(), user.getName(), cloudinaryService.getImageUrl(user.getImageKey()), user.getEmail(), user.getRole());
    }

    public UserResponse updateById(UserUpdateRequest req, Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BaseException(ErrorCodeNum.USER_NOT_FOUND, HttpStatus.NOT_FOUND));
        if (req.getEmail() != null) user.setEmail(req.getEmail());
        if (req.getName() != null) user.setName(req.getName());
        if (req.getRole() != null) user.setRole(req.getRole());
        userRepository.save(user);
        return new UserResponse(user.getId(), user.getName(), cloudinaryService.getImageUrl(user.getImageKey()), user.getEmail(), user.getRole());
    }

    public SuccessResponse updatePassword(PasswordChangeRequest req, Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BaseException(ErrorCodeNum.USER_NOT_FOUND, HttpStatus.NOT_FOUND));
        if (req.getPassword() != null && securityConfig.passwordEncoder().matches(req.getPassword(), user.getPassword())) {
            user.setPassword(securityConfig.passwordEncoder().encode(req.getNewPassword()));
            userRepository.save(user);
            return new SuccessResponse(200, 2000, "Change password successfully.", LocalDateTime.now());
        }
        throw new BaseException(ErrorCodeNum.INVALID_PASSWORD, HttpStatus.BAD_REQUEST);
    }

    public UserResponse updateAvatar(AvatarChangeRequest req, Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BaseException(ErrorCodeNum.USER_NOT_FOUND, HttpStatus.NOT_FOUND));
        user.setImageKey(cloudinaryService.upload(req.getFile(), "spagts-project"));
        userRepository.save(user);
        return new UserResponse(user.getId(), user.getName(), cloudinaryService.getImageUrl(user.getImageKey()), user.getEmail(), user.getRole());
    }
    public SuccessResponse deleteById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BaseException(ErrorCodeNum.USER_NOT_FOUND, HttpStatus.NOT_FOUND));
        userRepository.deleteById(id);
        return new SuccessResponse(200, 2001, "Delete user with id" + id + "successfully.", LocalDateTime.now());
    }
}