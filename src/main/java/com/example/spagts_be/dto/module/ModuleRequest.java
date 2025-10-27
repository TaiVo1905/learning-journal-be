package com.example.spagts_be.dto.module;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ModuleRequest {

    @NotBlank(message = "Module name can't be blank.")
    private String name;

    @NotNull(message = "Teacher's id can't be null.")
    private Long teacherId;
}