package com.example.spagts_be.dto.classes;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ClassRequest {

    @NotBlank(message = "Class name can't be blank.")
    private String name;

    @NotNull(message = "Teacher's id can't be null.")
    private Long teacherId;
}