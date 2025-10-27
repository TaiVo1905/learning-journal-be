package com.example.spagts_be.dto.shared;

import lombok.Data;

@Data
public class SimpleUserResponse {
    private Long id;
    private String name;
    private String imageUrl;
}