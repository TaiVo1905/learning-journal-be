package com.example.spagts_be.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "semester_goals")
public class SemesterGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_expected_course", columnDefinition = "TEXT", nullable = false)
    private String studentExpectedCourse;

    @Column(name = "student_expected_teacher", columnDefinition = "TEXT", nullable = false)
    private String studentExpectedTeacher;

    @Column(name = "student_expected_themselves", columnDefinition = "TEXT", nullable = false)
    private String studentExpectedThemselves;

    @Column(name = "student_evaluation", columnDefinition = "TEXT")
    private String studentEvaluation;

    @Column(name = "teacher_evaluation", columnDefinition = "TEXT")
    private String teacherEvaluation;

    @Column(nullable = false)
    private Short semester;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "modules_id", nullable = false)
    private Module module;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private User student;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}