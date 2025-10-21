package com.example.spagts_be.dto.auth;

import com.example.spagts_be.entity.Role;

public record UserResponse (String name, String email, Role role) {
}
