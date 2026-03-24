package com.rahul.college_teacher.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "teacher_profiles")
@Data
public class TeacherProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String phone;
    private String address;
    private String qualification;
    private Integer experienceYears;

    @OneToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    protected TeacherProfile() {
    }

    public TeacherProfile(String phone, String address, String qualification, Integer experienceYears) {
        this.phone = phone;
        this.address = address;
        this.qualification = qualification;
        this.experienceYears = experienceYears;
    }

    void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

}
