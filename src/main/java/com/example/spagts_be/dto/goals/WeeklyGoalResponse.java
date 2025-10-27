package com.example.spagts_be.dto.goal;

import lombok.Data;

import java.time.LocalDate;

@Data
public class WeeklyGoalResponse {
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private String goalContent;
    private Boolean isCompleted;
    private Long studentId;
    private Integer semester;
}