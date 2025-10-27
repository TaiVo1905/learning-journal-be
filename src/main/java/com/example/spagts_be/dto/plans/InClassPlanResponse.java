package com.example.spagts_be.dto.plans;

import com.example.spagts_be.dto.module.ModuleResponse;
import com.example.spagts_be.dto.shared.SimpleUserResponse;
import lombok.Data;

import java.time.LocalDate;

@Data
public class InClassPlanResponse {

    private LocalDate date;
    private String lessonLearned;
    private String self_assessment;
    private String difficulties;
    private String plan_to_improve;
    private Boolean problem_solved;
    private ModuleResponse module;
    private Integer semester;
    private SimpleUserResponse student;
}