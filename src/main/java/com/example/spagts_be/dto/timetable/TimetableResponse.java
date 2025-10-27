package com.example.spagts_be.dto.timetable;

import com.example.spagts_be.entity.TimetableType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TimetableResponse {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime start;
    private LocalDateTime end;
    private boolean allDay;
    private String color;
    private Long moduleId;
    private Long planId;
    private TimetableType type;
    private Integer semester;
    private Long userId;
}