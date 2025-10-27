package com.example.spagts_be.dto.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class PasswordChangeRequest {
    @NotBlank(message = "Password can't be blank.")
    @Length(min = 8, message = "Password must be at least 8 characters long.")
    private String password;
    @NotBlank(message = "Password can't be blank.")
    @Length(min = 8, message = "Password must be at least 8 characters long.")
    private String newPassword;
}
