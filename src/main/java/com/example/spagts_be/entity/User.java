import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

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

    @OneToMany(mappedBy = "teacher")
    private Set<ClassEntity> taughtClasses;

    @OneToMany(mappedBy = "teacher")
    private Set<Module> taughtModules;

    @ManyToMany(mappedBy = "students")
    private Set<ClassEntity> classes;

    @OneToMany(mappedBy = "student")
    private Set<WeeklyGoal> weeklyGoals;

    @OneToMany(mappedBy = "student")
    private Set<SelfStudyPlan> selfStudyPlans;

    @OneToMany(mappedBy = "student")
    private Set<InClassPlan> inClassPlans;

    @OneToMany(mappedBy = "student")
    private Set<SemesterGoal> semesterGoals;

    @OneToMany(mappedBy = "commenter")
    private Set<Comment> comments;

    @OneToMany(mappedBy = "replier")
    private Set<Reply> replies;

    @OneToMany(mappedBy = "user")
    private Set<Timetable> timetables;

    @OneToMany(mappedBy = "student")
    private Set<Certificate> certificates;

     @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}