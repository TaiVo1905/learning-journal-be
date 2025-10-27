package com.example.spagts_be.dto.plans;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class InClassPlanRequest {

    private LocalDate date;
    private String lessonLearned;
    private String self_assessment;
    private String difficulties;
    private String plan_to_improve;
    private Boolean problem_solved;
    private Long module_id;

    @NotNull(message = "Semester can't be null.")
    private Integer semester;
}