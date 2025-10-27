package com.example.spagts_be.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "self_study_plans")
public class SelfStudyPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    @Column(name = "lesson_learned", columnDefinition = "TEXT")
    private String lessonLearned;

    @Column(name = "time_allocation")
    private Integer timeAllocation;

    @Column(name = "learning_resources", columnDefinition = "TEXT")
    private String learningResources;

    @Column(name = "learning_activities", columnDefinition = "TEXT")
    private String learningActivities;

    private Integer concentration;

    @Column(name = "follow_plan_reflection", columnDefinition = "TEXT")
    private String followPlanReflection;

    @Column(columnDefinition = "TEXT")
    private String evaluation;

    @Column(name = "reinforcing_techniques", columnDefinition = "TEXT")
    private String reinforcingTechniques;

    @Column(columnDefinition = "TEXT")
    private String note;

    @Column(nullable = false)
    private Short semester;

    @ManyToOne
    @JoinColumn(name = "module_id")
    private Module module;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private User student;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}