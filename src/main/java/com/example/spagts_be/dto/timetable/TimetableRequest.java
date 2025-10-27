package com.example.spagts_be.dto.timetable;

import com.example.spagts_be.entity.TimetableType;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TimetableRequest {

    @NotBlank(message = "Title can't be blank.")
    private String title;

    private String description;

    @NotNull(message = "Start time can't be null.")
    private LocalDateTime start;

    @NotNull(message = "End time can't be null.")
    @Future(message = "End time must be in the future.")
    private LocalDateTime end;

    private boolean allDay = false;
    private String color;
    private Long moduleId;
    private Long planId;
    private TimetableType type;
    private Integer semester;
}