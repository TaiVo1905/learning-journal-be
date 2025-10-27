package com.example.spagts_be.dto.plans;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class SelfStudyPlanRequest {

    private LocalDate date;
    private String lessonLearned;
    private Integer timeAllocation;
    private String learningResources;
    private String learningActivities;
    private Integer concentration;
    private String followPlanReflection;
    private String evaluation;
    private String reinforcingTechniques;
    private String note;
    private Long moduleId;

    @NotNull(message = "Semester can't be null.")
    private Integer semester;
}