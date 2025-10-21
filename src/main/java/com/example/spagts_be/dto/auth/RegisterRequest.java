package com.example.spagts_be.dto.auth;

import com.example.spagts_be.entity.Role;

public record RegisterRequest(String name, String email, String password, Role role) {

}
