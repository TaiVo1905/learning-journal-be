package com.example.spagts_be.entity;

import com.example.spagts_be.dto.shared.SimpleUserResponse;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;


@Data
@Entity
@Table(name = "users")
public class User extends SimpleUserResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "image_key", nullable = false)
    private String imageKey;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // --- Mối quan hệ ---

    @OneToOne(mappedBy = "teacher")
    private ClassEntity taughtClass;

    @OneToMany(mappedBy = "teacher")
    @ToString.Exclude
    private List<Module> taughtModules;

    @ManyToMany(mappedBy = "students")
    @ToString.Exclude
    private Set<ClassEntity> classes;

    @OneToMany(mappedBy = "student")
    @ToString.Exclude
    private Set<WeeklyGoal> weeklyGoals;

    @OneToMany(mappedBy = "student")
    @ToString.Exclude
    private Set<SelfStudyPlan> selfStudyPlans;

    @OneToMany(mappedBy = "student")
    @ToString.Exclude
    private Set<InClassPlan> inClassPlans;

    @OneToMany(mappedBy = "student")
    @ToString.Exclude
    private Set<SemesterGoal> semesterGoals;

    @OneToMany(mappedBy = "user")
    @ToString.Exclude
    private Set<Timetable> timetables;

    @OneToMany(mappedBy = "student")
    @ToString.Exclude
    private Set<Certificate> certificates;
}