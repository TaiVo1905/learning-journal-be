package com.example.spagts_be.dto.user;

import com.example.spagts_be.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserCreateRequest {

    @NotBlank(message = "Name can't be blank.")
    @Size(min = 3, max = 100)
    private String name;

    @NotBlank(message = "Email can't be blank.")
    @Email(message = "Email isn't valid format.")
    private String email;

    @NotBlank(message = "Password can't be blank.")
    @Size(min = 8, message = "Password must be at least 8 characters long.")
    private String password;

    @NotNull(message = "Role can't be blank.")
    private Role role;
}