package com.example.spagts_be.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@Entity
@Table(name = "modules")
public class Module {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", nullable = false)
    private User teacher;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // --- Mối quan hệ ---

    @ManyToMany(mappedBy = "modules")
    private Set<ClassEntity> classes;

    @OneToMany(mappedBy = "module")
    private Set<SelfStudyPlan> selfStudyPlans;

    @OneToMany(mappedBy = "module")
    private Set<InClassPlan> inClassPlans;

    @OneToMany(mappedBy = "module")
    private Set<SemesterGoal> semesterGoals;

    @OneToMany(mappedBy = "module")
    private Set<Timetable> timetables;
}