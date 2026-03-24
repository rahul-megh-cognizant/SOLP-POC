package com.rahul.college_teacher.models;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Entity
@Data
@Table(name = "student_teacher_assignments", uniqueConstraints = @UniqueConstraint(columnNames = "studentId"))
public class StudentTeacherAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long studentId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    private Instant assignedAt;

    protected StudentTeacherAssignment() {
    }

    public StudentTeacherAssignment(Long studentId, Teacher teacher) {
        this.studentId = studentId;
        this.teacher = teacher;
        this.assignedAt = Instant.now();
    }
}
