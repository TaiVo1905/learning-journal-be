package com.example.spagts_be.dto.classes;

import com.example.spagts_be.dto.shared.SimpleUserResponse;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ClassResponse {
    private Long id;
    private String name;
    private SimpleUserResponse teacher;
}