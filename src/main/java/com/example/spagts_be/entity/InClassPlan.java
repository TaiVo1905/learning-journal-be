package com.example.spagts_be.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "in_class_plans")
public class InClassPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    @Column(name = "lesson_learned", columnDefinition = "TEXT")
    private String lessonLearned;

    @Column(name = "self_assessment")
    private Integer selfAssessment;

    @Column(columnDefinition = "TEXT")
    private String difficulties;

    @Column(name = "plan_to_improve", columnDefinition = "TEXT")
    private String planToImprove;

    @Column(name = "problem_solved")
    private Boolean problemSolved;

    @Column(nullable = false)
    private Short semester;

    @ManyToOne(fetch = FetchType.LAZY)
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