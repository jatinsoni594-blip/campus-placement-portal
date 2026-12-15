
package com.example.campus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "placement_applications",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_student_placement",
            columnNames = {"student_id", "placement_id"}
        )
    }
)
public class PlacementApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "placement_id", nullable = false)
    private Placement placement;

    @Column(nullable = false)
    private String status = "APPLIED";

    @Column(nullable = false, updatable = false)
    private LocalDateTime appliedAt;

    public PlacementApplication() {
    }

    @PrePersist
    public void setApplicationDate() {
        if (appliedAt == null) {
            appliedAt = LocalDateTime.now();
        }
    }

    public Long getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Placement getPlacement() {
        return placement;
    }

    public void setPlacement(Placement placement) {
        this.placement = placement;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }
}

