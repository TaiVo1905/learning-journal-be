package com.example.spagts_be.controller;

import com.example.spagts_be.dto.success.SuccessResponse;
import com.example.spagts_be.dto.user.*;
import com.example.spagts_be.entity.Role;
import com.example.spagts_be.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getMe(Authentication auth) {
        return ResponseEntity.ok(userService.getMe(auth));
    }

    @GetMapping()
    public ResponseEntity<List<UserResponse>> getUsers() {
        return ResponseEntity.ok(userService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id, @RequestParam Optional<Role> role) {
        if (role.isPresent()) {
            return ResponseEntity.ok(userService.getByIdAndRole(id, role));
        }
        ;
        return ResponseEntity.ok(userService.getById(id));
    }

    @PostMapping()
    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid UserCreateRequest req) {
        return ResponseEntity.ok(userService.create(req));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponse> updateUserById(@RequestBody @Valid UserUpdateRequest req, @PathVariable Long id) {
        return ResponseEntity.ok(userService.updateById(req, id));
    }

    @PatchMapping("/{id}/password")
    public ResponseEntity<SuccessResponse> updateUserPassword(@RequestBody @Valid PasswordChangeRequest req, @PathVariable Long id) {
        return ResponseEntity.ok(userService.updatePassword(req, id));
    }

    @PostMapping("/{id}/avatar")
    public ResponseEntity<UserResponse> updateUserPassword(@ModelAttribute @Valid AvatarChangeRequest req, @PathVariable Long id) {
        return ResponseEntity.ok(userService.updateAvatar(req, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SuccessResponse> deleteUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.deleteById(id));
    }
}

