package com.example.spagts_be.dto.user;

import com.example.spagts_be.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateRequest {

    @Size(min = 3, max = 100)
    private String name;

    @Email(message = "Email isn't valid format.")
    private String email;

    private Role role;
}