package com.example.spagts_be.dto.success;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class SuccessResponse {
    private int status;
    private int successCode;
    private String message;
    private LocalDateTime timestamp;
}
