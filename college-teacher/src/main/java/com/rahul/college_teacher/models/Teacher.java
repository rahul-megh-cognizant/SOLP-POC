package com.rahul.college_teacher.models;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.rahul.college_teacher.models.enums.Gender;
import com.rahul.college_teacher.models.enums.TeacherStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "teachers")
@Data
public class Teacher {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true, nullable = false)
    private String teacherCode;

    @CreationTimestamp
    @Column(updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;

    private Instant hireDate;

    private TeacherStatus status;

    private Gender gender;

    @OneToOne(mappedBy = "teacher", cascade = CascadeType.ALL, orphanRemoval = true)
    private TeacherProfile profile;

    @OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TeacherSubject> subjects = new ArrayList<>();

    protected Teacher() {
    }

    public Teacher(String teacherCode, String firstName, String lastName, String email, Gender gender) {
        this.teacherCode = teacherCode;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.status = TeacherStatus.ACTIVE;
        this.hireDate = Instant.now();
        this.gender = gender;
    }

    public void attachProfile(TeacherProfile profile) {
        this.profile = profile;
        profile.setTeacher(this);
    }

    public void addSubject(TeacherSubject subject) {
        subjects.add(subject);
        subject.setTeacher(this);
    }

}
