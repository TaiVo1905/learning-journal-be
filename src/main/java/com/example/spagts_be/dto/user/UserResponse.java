package com.example.spagts_be.dto.user;

import com.example.spagts_be.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String name;
    private String imageUrl;
    private String email;
    private Role role;
}