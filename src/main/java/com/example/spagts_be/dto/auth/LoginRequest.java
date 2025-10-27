package com.example.spagts_be.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class LoginRequest {

    @NotBlank(message = "Email can't be blank.")
    @Email(message = "Email is not valid format.")
    private String email;

    @NotBlank(message = "Password can't be blank.")
    private String password;
}