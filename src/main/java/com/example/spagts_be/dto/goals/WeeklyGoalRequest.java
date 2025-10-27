package com.example.spagts_be.dto.goal;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class WeeklyGoalRequest {

    @NotNull(message = "Start date can't be null.")
    private LocalDate startDate;

    @NotNull(message = "End date can't be null.")
    @FutureOrPresent(message = "End date must be in the present or future.")
    private LocalDate endDate;

    @NotBlank(message = "Goal content can't be blank.")
    private String goalContent;

    @NotNull(message = "Semester can't be null.")
    private Integer semester;
}