package com.example.spagts_be.dto.module;

import com.example.spagts_be.dto.shared.SimpleUserResponse;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ModuleResponse {
    private Long id;
    private String name;
    private SimpleUserResponse teacher;
}