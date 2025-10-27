package com.example.spagts_be.dto.plans;

import com.example.spagts_be.dto.module.ModuleResponse;
import com.example.spagts_be.dto.shared.SimpleUserResponse;
import lombok.Data;

import java.time.LocalDate;

@Data
public class SelfStudyPlanReponse {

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
    private ModuleResponse module;
    private Integer semester;
    private SimpleUserResponse student;
}